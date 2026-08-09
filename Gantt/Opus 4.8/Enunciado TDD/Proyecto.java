import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Representa un conjunto de tareas y ejecuta el algoritmo del Metodo de la Ruta
 * Critica (CPM).
 *
 * Al construirse:
 *   1. Valida que el grafo de dependencias no tenga ciclos.
 *   2. Calcula el ES (inicio mas temprano) de cada tarea (pasada adelante).
 *   3. Calcula el LS (inicio mas tardio) de cada tarea (pasada atras).
 */
public class Proyecto {

    private final List<Tarea> tareas;
    private int duracionTotal;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);

        List<Tarea> ordenTopologico = ordenarTopologicamente(this.tareas);
        calcularES(ordenTopologico);
        calcularLS(ordenTopologico);
    }

    public List<Tarea> getTareas() {
        return new ArrayList<>(tareas);
    }

    public int getDuracionTotal() {
        return duracionTotal;
    }

    /**
     * Devuelve las tareas criticas (holgura 0) ordenadas por su ES.
     */
    public List<Tarea> getRutaCritica() {
        List<Tarea> ruta = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getLS() - t.getES() == 0) {
                ruta.add(t);
            }
        }
        ruta.sort(Comparator.comparingInt(Tarea::getES));
        return ruta;
    }

    /**
     * Orden topologico usando el algoritmo de Kahn. Como las aristas van de una
     * predecesora hacia la tarea que depende de ella, se calcula el grado de
     * entrada como la cantidad de predecesoras de cada tarea. Si no se pueden
     * procesar todas las tareas, existe un ciclo.
     */
    private List<Tarea> ordenarTopologicamente(List<Tarea> tareas) {
        // Grado de entrada: cantidad de dependencias (predecesoras) por tarea.
        Map<Tarea, Integer> gradoEntrada = new IdentityHashMap<>();
        Map<Tarea, List<Tarea>> sucesores = new IdentityHashMap<>();

        for (Tarea t : tareas) {
            gradoEntrada.putIfAbsent(t, 0);
            sucesores.putIfAbsent(t, new ArrayList<>());
        }

        for (Tarea t : tareas) {
            for (Tarea pred : t.getDependencias()) {
                sucesores.computeIfAbsent(pred, k -> new ArrayList<>()).add(t);
                gradoEntrada.merge(t, 1, Integer::sum);
            }
        }

        // Cola de tareas sin predecesoras pendientes, respetando orden de insercion.
        List<Tarea> disponibles = new ArrayList<>();
        for (Tarea t : tareas) {
            if (gradoEntrada.get(t) == 0) {
                disponibles.add(t);
            }
        }

        List<Tarea> orden = new ArrayList<>();
        int i = 0;
        while (i < disponibles.size()) {
            Tarea actual = disponibles.get(i++);
            orden.add(actual);
            for (Tarea suc : sucesores.getOrDefault(actual, List.of())) {
                int restante = gradoEntrada.merge(suc, -1, Integer::sum);
                if (restante == 0) {
                    disponibles.add(suc);
                }
            }
        }

        if (orden.size() != tareas.size()) {
            throw new DependenciaCiclicaException();
        }
        return orden;
    }

    private void calcularES(List<Tarea> ordenTopologico) {
        duracionTotal = 0;
        for (Tarea t : ordenTopologico) {
            int es = 0;
            for (Tarea pred : t.getDependencias()) {
                es = Math.max(es, pred.getES() + pred.getDuracion());
            }
            t.setES(es);
            duracionTotal = Math.max(duracionTotal, es + t.getDuracion());
        }
    }

    private void calcularLS(List<Tarea> ordenTopologico) {
        // Sucesores de cada tarea.
        Map<Tarea, List<Tarea>> sucesores = new IdentityHashMap<>();
        for (Tarea t : ordenTopologico) {
            sucesores.putIfAbsent(t, new ArrayList<>());
        }
        for (Tarea t : ordenTopologico) {
            for (Tarea pred : t.getDependencias()) {
                sucesores.computeIfAbsent(pred, k -> new ArrayList<>()).add(t);
            }
        }

        // Pasada hacia atras: recorrer en orden topologico inverso.
        for (int i = ordenTopologico.size() - 1; i >= 0; i--) {
            Tarea t = ordenTopologico.get(i);
            List<Tarea> sucs = sucesores.getOrDefault(t, List.of());
            int lf;
            if (sucs.isEmpty()) {
                lf = duracionTotal;
            } else {
                lf = Integer.MAX_VALUE;
                for (Tarea s : sucs) {
                    lf = Math.min(lf, s.getLS());
                }
            }
            t.setLS(lf - t.getDuracion());
        }
    }

    /**
     * Construye un proyecto a partir de un CSV con columnas:
     * taskid,task_name,task_duration,task_ancestor
     *
     * Una fila puede referenciar como ancestro a una tarea aun no leida; en ese
     * caso se crea un proxy que se resuelve (nombre y duracion) al procesar la
     * fila real de esa tarea, manteniendo la misma referencia.
     */
    public static Proyecto cargarCSV(String csv) {
        // Tarea por id, y registro de cuales ya fueron resueltas (fila real leida).
        Map<String, Tarea> porId = new HashMap<>();
        Set<String> resueltas = new HashSet<>();
        // Orden de aparicion por taskid (respeta primera aparicion de la fila real).
        Map<String, Tarea> ordenInsercion = new LinkedHashMap<>();

        String[] lineas = csv.split("\\r?\\n");
        boolean primera = true;
        for (String linea : lineas) {
            if (linea == null || linea.trim().isEmpty()) {
                continue;
            }
            if (primera) {
                primera = false;
                continue; // encabezado
            }

            String[] campos = linea.split(",", -1);
            String taskId = campos[0].trim();
            String nombre = campos.length > 1 ? campos[1].trim() : "";
            int duracion = campos.length > 2 && !campos[2].trim().isEmpty()
                    ? Integer.parseInt(campos[2].trim())
                    : 0;
            String ancestorId = campos.length > 3 ? campos[3].trim() : "";

            // Resolver o crear la tarea de esta fila (puede existir como proxy).
            Tarea tarea = porId.get(taskId);
            if (tarea == null) {
                tarea = new Tarea(nombre, duracion);
                porId.put(taskId, tarea);
            } else {
                // Proxy previamente creado: completar nombre y duracion.
                tarea.setNombre(nombre);
                tarea.setDuracion(duracion);
            }
            resueltas.add(taskId);
            ordenInsercion.putIfAbsent(taskId, tarea);

            // Registrar dependencia con el ancestro (proxy si aun no existe).
            if (!ancestorId.isEmpty()) {
                Tarea ancestro = porId.get(ancestorId);
                if (ancestro == null) {
                    ancestro = new Tarea(null, 0); // proxy sin resolver
                    porId.put(ancestorId, ancestro);
                }
                tarea.addDependencia(ancestro);
            }
        }

        return new Proyecto(new ArrayList<>(ordenInsercion.values()));
    }
}
