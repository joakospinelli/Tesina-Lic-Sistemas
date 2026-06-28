import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Representa un proyecto: un conjunto de tareas relacionadas por dependencias.
 *
 * Al construirse, el proyecto ejecuta el Metodo del Camino Critico (CPM):
 *   - Pasada hacia adelante (forward): calcula el inicio temprano (ES) de cada tarea.
 *   - Pasada hacia atras (backward): calcula el inicio tardio (LS) de cada tarea.
 *
 * Con esa informacion puede determinarse la ruta critica del proyecto.
 */
public class Proyecto {
    private final List<Tarea> tareas;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        calcularES();
        calcularLS();
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    /**
     * Pasada hacia adelante. El inicio temprano de una tarea es 0 si no tiene
     * predecesoras, o el maximo de los fines tempranos de sus predecesoras.
     * Se itera hasta estabilizar (las dependencias forman un grafo aciclico).
     */
    private void calcularES() {
        for (Tarea t : tareas) {
            t.setES(0);
        }
        boolean cambio = true;
        while (cambio) {
            cambio = false;
            for (Tarea t : tareas) {
                int es = 0;
                for (Tarea dep : t.getDependencias()) {
                    es = Math.max(es, dep.getEF());
                }
                if (es != t.getES()) {
                    t.setES(es);
                    cambio = true;
                }
            }
        }
    }

    /**
     * Pasada hacia atras. La duracion del proyecto es el maximo fin temprano.
     * El fin tardio de una tarea sin sucesoras es la duracion del proyecto; en
     * caso contrario es el minimo inicio tardio de sus sucesoras. El inicio
     * tardio es LF - duracion. Se itera hasta estabilizar.
     */
    private void calcularLS() {
        int finProyecto = 0;
        for (Tarea t : tareas) {
            finProyecto = Math.max(finProyecto, t.getEF());
        }

        Map<Tarea, List<Tarea>> sucesoras = new HashMap<>();
        for (Tarea t : tareas) {
            sucesoras.put(t, new ArrayList<>());
        }
        for (Tarea t : tareas) {
            for (Tarea dep : t.getDependencias()) {
                if (sucesoras.containsKey(dep)) {
                    sucesoras.get(dep).add(t);
                }
            }
        }

        for (Tarea t : tareas) {
            t.setLS(finProyecto - t.getDuracion());
        }

        boolean cambio = true;
        while (cambio) {
            cambio = false;
            for (Tarea t : tareas) {
                List<Tarea> sucs = sucesoras.get(t);
                int lf;
                if (sucs.isEmpty()) {
                    lf = finProyecto;
                } else {
                    lf = Integer.MAX_VALUE;
                    for (Tarea s : sucs) {
                        lf = Math.min(lf, s.getLS());
                    }
                }
                int ls = lf - t.getDuracion();
                if (ls != t.getLS()) {
                    t.setLS(ls);
                    cambio = true;
                }
            }
        }
    }

    /**
     * Devuelve las tareas que forman la ruta critica, es decir, aquellas sin
     * holgura (ES == LS), conservando el orden en que fueron declaradas.
     */
    public List<Tarea> getRutaCritica() {
        List<Tarea> criticas = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.esCritica()) {
                criticas.add(t);
            }
        }
        return criticas;
    }

    /**
     * Construye un proyecto a partir de un CSV con el formato:
     *   taskid,task_name,task_duration,task_ancestor
     * donde task_ancestor es el id (o ids separados por espacio) de las tareas
     * predecesoras, o vacio si no tiene.
     */
    public static Proyecto cargarCSV(String csv) {
        String[] lineas = csv.split("\\r?\\n");
        Map<String, Tarea> porId = new LinkedHashMap<>();
        Map<String, String> ancestrosPorId = new LinkedHashMap<>();

        for (int i = 1; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty()) {
                continue;
            }
            String[] campos = linea.split(",", -1);
            String id = campos[0].trim();
            String nombre = campos[1].trim();
            int duracion = Integer.parseInt(campos[2].trim());
            String ancestros = campos.length > 3 ? campos[3].trim() : "";

            porId.put(id, new Tarea(nombre, duracion));
            ancestrosPorId.put(id, ancestros);
        }

        for (Map.Entry<String, String> entry : ancestrosPorId.entrySet()) {
            String ancestros = entry.getValue();
            if (ancestros.isEmpty()) {
                continue;
            }
            Tarea tarea = porId.get(entry.getKey());
            for (String ancestroId : ancestros.split("\\s+")) {
                Tarea ancestro = porId.get(ancestroId.trim());
                if (ancestro != null) {
                    tarea.addDependencia(ancestro);
                }
            }
        }

        return new Proyecto(new ArrayList<>(porId.values()));
    }
}
