import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Modelo del diagrama de Gantt.
 *
 * Conoce la informacion del CSV (todas las tareas con su duracion y
 * predecesoras) y aplica el metodo del camino critico (CPM):
 *   - Pasada hacia adelante  -> comienzo y fin temprano (ES / EF)
 *   - Pasada hacia atras      -> comienzo y fin tardio  (LS / LF)
 *   - Holgura = LS - ES; las tareas con holgura 0 forman el camino critico.
 */
public class GanttDiagram {

    /** Todas las tareas del modelo, indexadas por id y en orden de insercion. */
    private final Map<String, Task> tasks = new LinkedHashMap<>();

    /** Sucesoras de cada tarea (grafo inverso al de ancestros). */
    private final Map<String, List<String>> successors = new HashMap<>();

    /** Orden topologico de las tareas, calculado al ejecutar el CPM. */
    private List<Task> topologicalOrder = new ArrayList<>();

    private int projectDuration;
    private boolean calculated;

    public void addTask(Task task) {
        if (tasks.containsKey(task.getId())) {
            throw new IllegalArgumentException("Existe mas de una tarea con el id '" + task.getId() + "'.");
        }
        tasks.put(task.getId(), task);
        calculated = false;
    }

    public static GanttDiagram fromTasks(List<Task> taskList) {
        GanttDiagram diagram = new GanttDiagram();
        for (Task task : taskList) {
            diagram.addTask(task);
        }
        return diagram;
    }

    public Task getTask(String id) {
        return tasks.get(id);
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks.values());
    }

    public int getProjectDuration() {
        ensureCalculated();
        return projectDuration;
    }

    /**
     * Ejecuta el calculo completo del CPM: valida el grafo, obtiene el orden
     * topologico y realiza las pasadas hacia adelante y hacia atras.
     */
    public void calculate() {
        validateAncestors();
        buildSuccessors();
        this.topologicalOrder = topologicalSort();
        forwardPass();
        backwardPass();
        calculated = true;
    }

    private void validateAncestors() {
        for (Task task : tasks.values()) {
            for (String ancestorId : task.getAncestorIds()) {
                if (!tasks.containsKey(ancestorId)) {
                    throw new IllegalStateException("La tarea '" + task.getId()
                            + "' referencia un ancestro inexistente: '" + ancestorId + "'.");
                }
            }
        }
    }

    private void buildSuccessors() {
        successors.clear();
        for (String id : tasks.keySet()) {
            successors.put(id, new ArrayList<>());
        }
        for (Task task : tasks.values()) {
            for (String ancestorId : task.getAncestorIds()) {
                successors.get(ancestorId).add(task.getId());
            }
        }
    }

    /** Ordena las tareas respetando sus dependencias (algoritmo de Kahn). */
    private List<Task> topologicalSort() {
        Map<String, Integer> inDegree = new HashMap<>();
        for (Task task : tasks.values()) {
            inDegree.put(task.getId(), task.getAncestorIds().size());
        }

        Deque<String> queue = new ArrayDeque<>();
        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }

        List<Task> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            String id = queue.poll();
            order.add(tasks.get(id));
            for (String successorId : successors.get(id)) {
                int updated = inDegree.get(successorId) - 1;
                inDegree.put(successorId, updated);
                if (updated == 0) {
                    queue.add(successorId);
                }
            }
        }

        if (order.size() != tasks.size()) {
            throw new IllegalStateException("El grafo de tareas contiene un ciclo de dependencias.");
        }
        return order;
    }

    /** Pasada hacia adelante: calcula comienzo temprano (ES) y fin temprano (EF). */
    private void forwardPass() {
        projectDuration = 0;
        for (Task task : topologicalOrder) {
            int earlyStart = 0;
            for (String ancestorId : task.getAncestorIds()) {
                earlyStart = Math.max(earlyStart, tasks.get(ancestorId).getEarlyFinish());
            }
            task.setEarlyStart(earlyStart);
            task.setEarlyFinish(earlyStart + task.getDuration());
            projectDuration = Math.max(projectDuration, task.getEarlyFinish());
        }
    }

    /** Pasada hacia atras: calcula fin tardio (LF) y comienzo tardio (LS). */
    private void backwardPass() {
        for (int i = topologicalOrder.size() - 1; i >= 0; i--) {
            Task task = topologicalOrder.get(i);
            List<String> taskSuccessors = successors.get(task.getId());

            int lateFinish;
            if (taskSuccessors.isEmpty()) {
                lateFinish = projectDuration;
            } else {
                lateFinish = Integer.MAX_VALUE;
                for (String successorId : taskSuccessors) {
                    lateFinish = Math.min(lateFinish, tasks.get(successorId).getLateStart());
                }
            }
            task.setLateFinish(lateFinish);
            task.setLateStart(lateFinish - task.getDuration());
        }
    }

    /**
     * Devuelve las tareas del camino critico (holgura cero), ordenadas por
     * su comienzo temprano.
     */
    public List<Task> getCriticalPath() {
        ensureCalculated();
        List<Task> critical = new ArrayList<>();
        for (Task task : topologicalOrder) {
            if (task.isCritical()) {
                critical.add(task);
            }
        }
        critical.sort(Comparator.comparingInt(Task::getEarlyStart).thenComparing(Task::getId));
        return critical;
    }

    public List<Task> getTasksInTopologicalOrder() {
        ensureCalculated();
        return new ArrayList<>(topologicalOrder);
    }

    private void ensureCalculated() {
        if (!calculated) {
            calculate();
        }
    }
}
