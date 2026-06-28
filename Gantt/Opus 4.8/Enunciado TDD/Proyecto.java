import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Modela un proyecto compuesto por tareas y aplica el Metodo del Camino Critico
 * (CPM). Al construirse calcula el ES (Early Start) y el LS (Late Start) de cada
 * tarea mediante una pasada hacia adelante y otra hacia atras.
 */
public class Proyecto {

    private final List<Tarea> tareas;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        calcular();
    }

    public List<Tarea> getTareas() {
        return tareas;
    }

    /** Lista de tareas criticas (sin holgura): aquellas en las que ES == LS. */
    public List<Tarea> getRutaCritica() {
        List<Tarea> criticas = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getES() == t.getLS()) {
                criticas.add(t);
            }
        }
        return criticas;
    }

    private void calcular() {
        pasadaAdelante();
        int duracionProyecto = duracionTotal();
        pasadaAtras(duracionProyecto);
    }

    /** Pasada hacia adelante: ES = max(EF de predecesoras), EF = ES + duracion. */
    private void pasadaAdelante() {
        for (Tarea t : tareas) {
            calcularES(t);
        }
    }

    private int calcularES(Tarea t) {
        int es = 0;
        for (Tarea pred : t.getDependencias()) {
            int efPred = calcularES(pred) + pred.getDuracion();
            es = Math.max(es, efPred);
        }
        t.setES(es);
        return es;
    }

    /** Duracion total del proyecto = maximo EF (ES + duracion) de todas las tareas. */
    private int duracionTotal() {
        int total = 0;
        for (Tarea t : tareas) {
            total = Math.max(total, t.getES() + t.getDuracion());
        }
        return total;
    }

    /**
     * Pasada hacia atras: LF = min(LS de sucesoras) o la duracion del proyecto si
     * no tiene sucesoras; LS = LF - duracion.
     */
    private void pasadaAtras(int duracionProyecto) {
        Map<Tarea, List<Tarea>> sucesoras = construirSucesoras();
        Map<Tarea, Integer> memo = new HashMap<>();
        for (Tarea t : tareas) {
            calcularLS(t, sucesoras, duracionProyecto, memo);
        }
    }

    private int calcularLS(Tarea t, Map<Tarea, List<Tarea>> sucesoras,
                           int duracionProyecto, Map<Tarea, Integer> memo) {
        Integer cacheado = memo.get(t);
        if (cacheado != null) {
            return cacheado;
        }
        List<Tarea> sucs = sucesoras.get(t);
        int lf;
        if (sucs == null || sucs.isEmpty()) {
            lf = duracionProyecto;
        } else {
            lf = Integer.MAX_VALUE;
            for (Tarea suc : sucs) {
                lf = Math.min(lf, calcularLS(suc, sucesoras, duracionProyecto, memo));
            }
        }
        int ls = lf - t.getDuracion();
        t.setLS(ls);
        memo.put(t, ls);
        return ls;
    }

    /** Construye el mapa de tarea -> lista de sucesoras a partir de las dependencias. */
    private Map<Tarea, List<Tarea>> construirSucesoras() {
        Map<Tarea, List<Tarea>> sucesoras = new HashMap<>();
        for (Tarea t : tareas) {
            sucesoras.putIfAbsent(t, new ArrayList<>());
        }
        for (Tarea t : tareas) {
            for (Tarea pred : t.getDependencias()) {
                sucesoras.computeIfAbsent(pred, k -> new ArrayList<>()).add(t);
            }
        }
        return sucesoras;
    }

    /**
     * Construye un Proyecto a partir de un CSV con cabecera
     * {@code taskid,task_name,task_duration,task_ancestor}. El campo
     * {@code task_ancestor} admite varios ids separados por espacios.
     */
    public static Proyecto cargarCSV(String csv) {
        String[] lineas = csv.split("\\r?\\n");

        Map<String, Tarea> porId = new HashMap<>();
        List<Tarea> orden = new ArrayList<>();
        List<String[]> filas = new ArrayList<>();

        boolean cabecera = true;
        for (String linea : lineas) {
            if (linea.trim().isEmpty()) {
                continue;
            }
            if (cabecera) {
                cabecera = false;
                continue;
            }
            String[] campos = linea.split(",", -1);
            String id = campos[0].trim();
            String nombre = campos[1].trim();
            int duracion = Integer.parseInt(campos[2].trim());

            Tarea tarea = new Tarea(nombre, duracion);
            porId.put(id, tarea);
            orden.add(tarea);
            filas.add(campos);
        }

        for (int i = 0; i < orden.size(); i++) {
            String[] campos = filas.get(i);
            Tarea tarea = orden.get(i);
            if (campos.length > 3) {
                String ancestros = campos[3].trim();
                if (!ancestros.isEmpty()) {
                    for (String idAncestro : ancestros.split("\\s+")) {
                        Tarea pred = porId.get(idAncestro.trim());
                        if (pred != null) {
                            tarea.addDependencia(pred);
                        }
                    }
                }
            }
        }

        return new Proyecto(orden);
    }
}
