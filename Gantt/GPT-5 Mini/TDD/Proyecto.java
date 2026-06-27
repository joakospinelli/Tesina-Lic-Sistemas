import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Proyecto {
    private final List<Tarea> tareas;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        computeTimes();
    }

    public List<Tarea> getTareas() {
        return List.copyOf(tareas);
    }

    public List<Tarea> getRutaCritica() {
        List<Tarea> criticas = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getES() == t.getLS()) {
                criticas.add(t);
            }
        }
        return criticas;
    }

    private void computeTimes() {
        // Forward pass: compute ES for every task
        Map<Tarea, Integer> esMap = new HashMap<>();
        for (Tarea t : tareas) {
            computeES(t, esMap);
        }

        // Compute project duration (makespan)
        int projectDuration = 0;
        for (Tarea t : tareas) {
            int ef = esMap.get(t) + t.getDuracion();
            projectDuration = Math.max(projectDuration, ef);
        }

        // Backward pass: compute LS for every task
        Map<Tarea, Integer> lsMap = new HashMap<>();
        for (Tarea t : tareas) {
            computeLS(t, lsMap, projectDuration);
        }

        // Commit computed values to tasks
        for (Tarea t : tareas) {
            t.setES(esMap.get(t));
            t.setLS(lsMap.get(t));
        }
    }

    private int computeES(Tarea t, Map<Tarea, Integer> esMap) {
        if (esMap.containsKey(t)) return esMap.get(t);
        int es = 0;
        List<Tarea> preds = t.getPredecesores();
        if (!preds.isEmpty()) {
            int max = 0;
            for (Tarea p : preds) {
                int val = computeES(p, esMap) + p.getDuracion();
                if (val > max) max = val;
            }
            es = max;
        }
        esMap.put(t, es);
        return es;
    }

    private int computeLS(Tarea t, Map<Tarea, Integer> lsMap, int projectDuration) {
        if (lsMap.containsKey(t)) return lsMap.get(t);
        List<Tarea> succ = t.getSucesores();
        int ls;
        if (succ.isEmpty()) {
            ls = projectDuration - t.getDuracion();
        } else {
            int min = Integer.MAX_VALUE;
            for (Tarea s : succ) {
                int sLS = computeLS(s, lsMap, projectDuration);
                if (sLS < min) min = sLS;
            }
            ls = min - t.getDuracion();
        }
        lsMap.put(t, ls);
        return ls;
    }

    public static Proyecto cargarCSV(String csv) {
        // Expected format:
        // taskid,task_name,task_duration,task_ancestor
        String[] lines = csv.split("\\r?\\n");
        Map<String, Tarea> byId = new HashMap<>();
        List<String[]> rows = new ArrayList<>();
        for (int i = 1; i < lines.length; i++) { // skip header
            if (lines[i].trim().isEmpty()) continue;
            String[] parts = lines[i].split(",", -1);
            rows.add(parts);
            String id = parts[0].trim();
            String name = parts[1].trim();
            int dur = Integer.parseInt(parts[2].trim());
            byId.put(id, new Tarea(name, dur));
        }
        // Second pass: add dependencies
        for (String[] parts : rows) {
            String id = parts[0].trim();
            String ancestor = parts.length > 3 ? parts[3].trim() : "";
            if (!ancestor.isEmpty()) {
                Tarea child = byId.get(id);
                Tarea parent = byId.get(ancestor);
                if (parent != null && child != null) {
                    child.addDependencia(parent);
                }
            }
        }
        // Preserve order of input rows
        List<Tarea> ordered = new ArrayList<>();
        for (String[] parts : rows) {
            ordered.add(byId.get(parts[0].trim()));
        }
        return new Proyecto(ordered);
    }
}

