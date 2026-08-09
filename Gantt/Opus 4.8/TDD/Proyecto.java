import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Un proyecto es un conjunto de {@link Tarea}s relacionadas por dependencias.
 *
 * Al construirse, el proyecto:
 * <ol>
 *   <li>valida que el grafo de dependencias no tenga ciclos,</li>
 *   <li>calcula el ES (Early Start) de cada tarea con una pasada hacia adelante,</li>
 *   <li>calcula el LS (Late Start) de cada tarea con una pasada hacia atrás.</li>
 * </ol>
 * Con esos valores puede determinar la ruta crítica (las tareas con holgura 0).
 */
public class Proyecto {

    private final List<Tarea> tareas;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        List<Tarea> ordenTopologico = ordenarTopologicamente();
        calcularES(ordenTopologico);
        calcularLS(ordenTopologico);
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    /**
     * Devuelve la ruta crítica: las tareas con holgura 0 (ES == LS),
     * ordenadas por su Early Start.
     */
    public List<Tarea> getRutaCritica() {
        return tareas.stream()
                .filter(t -> t.getHolgura() == 0)
                .sorted(Comparator.comparingInt(Tarea::getES))
                .collect(Collectors.toList());
    }

    /** Duración total del proyecto = máximo (ES + duración) de todas sus tareas. */
    public int getDuracionTotal() {
        return tareas.stream()
                .mapToInt(t -> t.getES() + t.getDuracion())
                .max()
                .orElse(0);
    }

    // ------------------------------------------------------------------
    // Cálculo CPM
    // ------------------------------------------------------------------

    /**
     * Orden topológico (predecesoras antes que sucesoras) mediante DFS.
     * Lanza {@link DependenciaCiclicaException} si detecta un ciclo.
     */
    private List<Tarea> ordenarTopologicamente() {
        Set<Tarea> enProyecto = Collections.newSetFromMap(new IdentityHashMap<>());
        enProyecto.addAll(tareas);

        // 0/ausente = sin visitar, 1 = en proceso, 2 = terminado.
        Map<Tarea, Integer> estado = new IdentityHashMap<>();
        List<Tarea> orden = new ArrayList<>();

        for (Tarea t : tareas) {
            visitar(t, enProyecto, estado, orden);
        }
        return orden;
    }

    private void visitar(Tarea t, Set<Tarea> enProyecto, Map<Tarea, Integer> estado, List<Tarea> orden) {
        Integer st = estado.get(t);
        if (st != null && st == 2) {
            return;
        }
        if (st != null && st == 1) {
            throw new DependenciaCiclicaException(
                    "Dependencia cíclica detectada en la tarea: " + t.getNombre());
        }
        estado.put(t, 1);
        for (Tarea dependencia : t.getDependencias()) {
            if (enProyecto.contains(dependencia)) {
                visitar(dependencia, enProyecto, estado, orden);
            }
        }
        estado.put(t, 2);
        orden.add(t);
    }

    /** Pasada hacia adelante: ES(t) = max(ES(pred) + dur(pred)) sobre sus predecesoras. */
    private void calcularES(List<Tarea> ordenTopologico) {
        Set<Tarea> enProyecto = Collections.newSetFromMap(new IdentityHashMap<>());
        enProyecto.addAll(tareas);

        for (Tarea t : ordenTopologico) {
            int es = 0;
            for (Tarea pred : t.getDependencias()) {
                if (enProyecto.contains(pred)) {
                    es = Math.max(es, pred.getES() + pred.getDuracion());
                }
            }
            t.setES(es);
        }
    }

    /**
     * Pasada hacia atrás: LS(t) = LF(t) - dur(t), donde
     * LF(t) = min(LS(sucesora)) o, si no tiene sucesoras, la duración total.
     */
    private void calcularLS(List<Tarea> ordenTopologico) {
        int duracionTotal = getDuracionTotal();
        Map<Tarea, List<Tarea>> sucesoras = construirSucesoras();

        // Se recorre en orden inverso: primero las sucesoras, luego las predecesoras.
        List<Tarea> ordenInverso = new ArrayList<>(ordenTopologico);
        Collections.reverse(ordenInverso);

        for (Tarea t : ordenInverso) {
            List<Tarea> sigs = sucesoras.getOrDefault(t, Collections.emptyList());
            int lf;
            if (sigs.isEmpty()) {
                lf = duracionTotal;
            } else {
                lf = sigs.stream().mapToInt(Tarea::getLS).min().orElse(duracionTotal);
            }
            t.setLS(lf - t.getDuracion());
        }
    }

    /** Construye el mapa tarea -> lista de sucesoras dentro del proyecto. */
    private Map<Tarea, List<Tarea>> construirSucesoras() {
        Set<Tarea> enProyecto = Collections.newSetFromMap(new IdentityHashMap<>());
        enProyecto.addAll(tareas);

        Map<Tarea, List<Tarea>> sucesoras = new IdentityHashMap<>();
        for (Tarea t : tareas) {
            for (Tarea pred : t.getDependencias()) {
                if (enProyecto.contains(pred)) {
                    sucesoras.computeIfAbsent(pred, k -> new ArrayList<>()).add(t);
                }
            }
        }
        return sucesoras;
    }

    // ------------------------------------------------------------------
    // Carga desde CSV
    // ------------------------------------------------------------------

    /**
     * Construye un proyecto a partir de un CSV con las columnas:
     * {@code taskid,task_name,task_duration,task_ancestor}.
     *
     * Si una tarea referencia como ancestro a otra que todavía no fue leída,
     * se crea un proxy (tarea temporal) que se resuelve al procesar su fila real.
     */
    public static Proyecto cargarCSV(String csv) {
        Map<String, Tarea> porId = new LinkedHashMap<>();
        String[] lineas = csv.split("\n");

        // Se omite la cabecera (línea 0).
        for (int i = 1; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty()) {
                continue;
            }
            String[] campos = linea.split(",", -1);
            String id = campos[0].trim();
            String nombre = campos[1].trim();
            int duracion = Integer.parseInt(campos[2].trim());
            String ancestroId = campos.length > 3 ? campos[3].trim() : "";

            Tarea tarea = porId.get(id);
            if (tarea == null) {
                tarea = new Tarea(nombre, duracion);
                porId.put(id, tarea);
            } else {
                // Existía como proxy: se completan sus datos reales.
                tarea.resolver(nombre, duracion);
            }

            if (!ancestroId.isEmpty()) {
                Tarea ancestro = porId.get(ancestroId);
                if (ancestro == null) {
                    // Proxy: aún no leímos la fila de este ancestro.
                    ancestro = new Tarea(null, 0);
                    porId.put(ancestroId, ancestro);
                }
                tarea.addDependencia(ancestro);
            }
        }

        return new Proyecto(new ArrayList<>(porId.values()));
    }
}
