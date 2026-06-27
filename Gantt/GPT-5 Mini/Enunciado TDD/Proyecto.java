package src;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Proyecto {
    private final List<Tarea> tareas;

    public Proyecto(List<Tarea> tareas) {
        this.tareas = new ArrayList<>(tareas);
        // Ensure successor links are consistent with predecessors
        buildSuccessorsFromPredecessors();
        calcular();
    }

    public List<Tarea> getTareas() {
        return Collections.unmodifiableList(tareas);
    }

    public List<Tarea> getRutaCritica() {
        List<Tarea> ruta = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getES() == t.getLS()) {
                ruta.add(t);
            }
        }
        return ruta;
    }

    private void buildSuccessorsFromPredecessors() {
        // clear existing successors
        for (Tarea t : tareas) {
            t.getSucesores().clear();
        }
        for (Tarea t : tareas) {
            for (Tarea p : t.getPredecesores()) {
                p.addSucesor(t);
            }
        }
    }

    private void calcular() {
        // Forward pass (ES)
        List<Tarea> topo = topologicalSort();
        if (topo.isEmpty()) return;
        // initialize ES to 0
        for (Tarea t : topo) {
            t.setES(0);
        }
        for (Tarea t : topo) {
            for (Tarea s : t.getSucesores()) {
                int candidate = t.getES() + t.getDuracion();
                if (candidate > s.getES()) {
                    s.setES(candidate);
                }
            }
        }

        // project duration = max(ES + duracion)
        int projectDuration = 0;
        for (Tarea t : topo) {
            projectDuration = Math.max(projectDuration, t.getES() + t.getDuracion());
        }

        // Backward pass (LS)
        for (int i = topo.size() - 1; i >= 0; i--) {
            Tarea t = topo.get(i);
            if (t.getSucesores().isEmpty()) {
                t.setLS(projectDuration - t.getDuracion());
            } else {
                int min = Integer.MAX_VALUE;
                for (Tarea s : t.getSucesores()) {
                    min = Math.min(min, s.getLS() - t.getDuracion());
                }
                t.setLS(min);
            }
        }
    }

    private List<Tarea> topologicalSort() {
        Map<Tarea, Integer> indegree = new HashMap<>();
        for (Tarea t : tareas) {
            indegree.put(t, t.getPredecesores().size());
        }
        Queue<Tarea> q = new ArrayDeque<>();
        for (Map.Entry<Tarea, Integer> e : indegree.entrySet()) {
            if (e.getValue() == 0) q.add(e.getKey());
        }
        List<Tarea> order = new ArrayList<>();
        while (!q.isEmpty()) {
            Tarea u = q.remove();
            order.add(u);
            for (Tarea v : u.getSucesores()) {
                indegree.put(v, indegree.get(v) - 1);
                if (indegree.get(v) == 0) q.add(v);
            }
        }
        // If graph had cycles, order.size() < tareas.size(), but spec says acyclic.
        return order;
    }

    public static Proyecto cargarCSV(String rutaCSV) throws IOException {
        Path p = Paths.get(rutaCSV);
        List<String> lines = Files.readAllLines(p);
        Map<String, Tarea> map = new HashMap<>();
        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty()) continue;
            // simple CSV split (assume no commas inside fields)
            String[] parts = line.split(",", -1);
            if (parts.length < 4) {
                throw new IllegalArgumentException("Cada línea debe tener 4 campos: " + line);
            }
            String id = parts[0].trim();
            String nombre = parts[1].trim();
            String durStr = parts[2].trim();
            String ancestor = parts[3].trim();
            int dur = durStr.isEmpty() ? 0 : Integer.parseInt(durStr);
            Tarea t = map.get(id);
            if (t == null) {
                t = new Tarea(id, nombre, dur);
                map.put(id, t);
            } else {
                t.setNombre(nombre);
                t.setDuracion(dur);
            }
            if (!ancestor.isEmpty()) {
                Tarea a = map.get(ancestor);
                if (a == null) {
                    a = new Tarea(ancestor);
                    map.put(ancestor, a);
                }
                // tarea t has predecessor a
                t.addPredecesor(a);
            }
        }
        // preserve original order as in file
        List<Tarea> lista = new ArrayList<>();
        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",", -1);
            String id = parts[0].trim();
            Tarea t = map.get(id);
            if (t != null && !lista.contains(t)) lista.add(t);
        }
        // There might be ancestor-only tasks not present as primary rows; include them after
        for (Tarea t : map.values()) {
            if (!lista.contains(t)) lista.add(t);
        }

        return new Proyecto(lista);
    }
}

