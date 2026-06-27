import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class GanttModel {
    public final Map<String, Task> tasks = new LinkedHashMap<>();

    public void loadFromCsv(Path csvPath) throws IOException {
        List<String> lines = Files.readAllLines(csvPath);
        if (lines.isEmpty()) return;
        boolean hasHeader = lines.get(0).toLowerCase().contains("taskid");
        for (int i = hasHeader ? 1 : 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            // naive CSV split by comma - the enunciado doesn't mention quoted fields
            String[] parts = line.split(",", -1);
            if (parts.length < 4) {
                throw new IllegalArgumentException("Cada fila debe tener 4 columnas: taskid, task_name, task_duration, task_ancestor. Línea: " + (i+1));
            }
            String id = parts[0].trim();
            String name = parts[1].trim();
            int duration;
            try {
                duration = Integer.parseInt(parts[2].trim());
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("Duración inválida en línea " + (i+1) + ": " + parts[2]);
            }
            String ancestorField = parts[3].trim();
            Task t = new Task(id, name, duration);
            tasks.put(id, t);
            // temporarily store ancestor ids in a map keyed by task id
            if (!ancestorField.isEmpty()) {
                // store ancestor ids as a property on the name field using a convention map
                // We'll link predecessors after all tasks parsed by storing in extras map
                // Use a special map maintained locally
            }
        }

        // Link predecessors - second pass because ancestors may refer to tasks defined later
        Map<String, String> ancestorRaw = new HashMap<>();
        for (int i = hasHeader ? 1 : 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",", -1);
            String id = parts[0].trim();
            String ancestorField = parts[3].trim();
            ancestorRaw.put(id, ancestorField);
        }

        for (Map.Entry<String, String> e : ancestorRaw.entrySet()) {
            String id = e.getKey();
            String ancestorField = e.getValue();
            if (ancestorField.isEmpty()) continue;
            // allow multiple ancestors separated by ; or |
            String[] preds = ancestorField.split("[;|]");
            for (String p : preds) {
                String predId = p.trim();
                if (predId.isEmpty()) continue;
                Task pred = tasks.get(predId);
                Task cur = tasks.get(id);
                if (pred == null) {
                    throw new IllegalArgumentException("Predecesor desconocido " + predId + " para tarea " + id);
                }
                cur.predecessors.add(pred);
                pred.successors.add(cur);
            }
        }
    }

    public void computeEarlyLate() {
        List<Task> topo = topologicalSort();
        // forward pass
        for (Task t : topo) {
            int es = 0;
            for (Task p : t.predecessors) {
                es = Math.max(es, p.ef);
            }
            t.es = es;
            t.ef = t.es + t.duration;
        }
        int projectDuration = topo.stream().mapToInt(x -> x.ef).max().orElse(0);
        // backward pass
        // initialize terminal tasks
        for (Task t : topo) {
            if (t.successors.isEmpty()) {
                t.lf = projectDuration;
                t.ls = t.lf - t.duration;
            }
        }
        List<Task> rev = new ArrayList<>(topo);
        Collections.reverse(rev);
        for (Task t : rev) {
            if (!t.successors.isEmpty()) {
                int lf = Integer.MAX_VALUE;
                for (Task s : t.successors) {
                    lf = Math.min(lf, s.ls);
                }
                t.lf = lf;
                t.ls = t.lf - t.duration;
            }
        }
    }

    public List<Task> topologicalSort() {
        // Kahn's algorithm
        Map<Task, Integer> inDegree = new HashMap<>();
        for (Task t : tasks.values()) {
            inDegree.put(t, t.predecessors.size());
        }
        Deque<Task> q = new ArrayDeque<>();
        for (Map.Entry<Task, Integer> e : inDegree.entrySet()) {
            if (e.getValue() == 0) q.add(e.getKey());
        }
        List<Task> order = new ArrayList<>();
        while (!q.isEmpty()) {
            Task t = q.removeFirst();
            order.add(t);
            for (Task s : t.successors) {
                inDegree.put(s, inDegree.get(s) - 1);
                if (inDegree.get(s) == 0) q.addLast(s);
            }
        }
        if (order.size() != tasks.size()) {
            throw new IllegalStateException("El grafo de tareas contiene ciclos o tareas no conectadas correctamente.");
        }
        return order;
    }

    public List<Task> criticalTasks() {
        return tasks.values().stream().filter(t -> t.slack() == 0).collect(Collectors.toList());
    }

    public List<List<Task>> criticalPaths() {
        // find start tasks (no predecessors)
        List<Task> starts = tasks.values().stream().filter(t -> t.predecessors.isEmpty()).collect(Collectors.toList());
        List<List<Task>> results = new ArrayList<>();
        int projectDuration = tasks.values().stream().mapToInt(t -> t.ef).max().orElse(0);
        for (Task s : starts) {
            LinkedList<Task> path = new LinkedList<>();
            dfsCritical(s, path, results, projectDuration);
        }
        return results;
    }

    private void dfsCritical(Task cur, LinkedList<Task> path, List<List<Task>> results, int projectDuration) {
        if (cur.slack() != 0) return; // only follow critical tasks
        path.addLast(cur);
        if (cur.successors.isEmpty()) {
            // check if path length equals project duration
            int sum = path.stream().mapToInt(t -> t.duration).sum();
            int start = path.getFirst().es;
            if (sum + start == projectDuration) {
                results.add(new ArrayList<>(path));
            }
        } else {
            for (Task s : cur.successors) {
                dfsCritical(s, path, results, projectDuration);
            }
        }
        path.removeLast();
    }
}

