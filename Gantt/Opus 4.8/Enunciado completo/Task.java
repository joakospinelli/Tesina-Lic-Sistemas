import java.util.ArrayList;
import java.util.List;

/**
 * Representa una tarea del diagrama de Gantt.
 *
 * Contiene la informacion proveniente del CSV (id, nombre, duracion y
 * ancestros/predecesoras) y los valores calculados por el metodo del
 * camino critico (CPM): comienzo y fin temprano, comienzo y fin tardio.
 */
public class Task {

    private final String id;
    private final String name;
    private final int duration;

    /** Ids de las tareas predecesoras (ancestros) de la que depende esta tarea. */
    private final List<String> ancestorIds;

    private int earlyStart;   // comienzo temprano (ES)
    private int earlyFinish;  // fin temprano (EF)
    private int lateStart;    // comienzo tardio (LS)
    private int lateFinish;   // fin tardio (LF)

    public Task(String id, String name, int duration, List<String> ancestorIds) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id de la tarea no puede estar vacio.");
        }
        if (duration < 0) {
            throw new IllegalArgumentException("La duracion de la tarea '" + id + "' no puede ser negativa.");
        }
        this.id = id.trim();
        this.name = name == null ? "" : name.trim();
        this.duration = duration;
        this.ancestorIds = new ArrayList<>(ancestorIds == null ? List.of() : ancestorIds);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public List<String> getAncestorIds() {
        return ancestorIds;
    }

    public int getEarlyStart() {
        return earlyStart;
    }

    public void setEarlyStart(int earlyStart) {
        this.earlyStart = earlyStart;
    }

    public int getEarlyFinish() {
        return earlyFinish;
    }

    public void setEarlyFinish(int earlyFinish) {
        this.earlyFinish = earlyFinish;
    }

    public int getLateStart() {
        return lateStart;
    }

    public void setLateStart(int lateStart) {
        this.lateStart = lateStart;
    }

    public int getLateFinish() {
        return lateFinish;
    }

    public void setLateFinish(int lateFinish) {
        this.lateFinish = lateFinish;
    }

    /**
     * Holgura de la tarea: diferencia entre el comienzo tardio y el temprano.
     * Una holgura de cero indica que la tarea pertenece al camino critico.
     */
    public int getSlack() {
        return lateStart - earlyStart;
    }

    /** Una tarea es critica cuando su holgura es cero. */
    public boolean isCritical() {
        return getSlack() == 0;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) dur=%d ES=%d EF=%d LS=%d LF=%d holgura=%d%s",
                id, name, duration, earlyStart, earlyFinish, lateStart, lateFinish,
                getSlack(), isCritical() ? " [CRITICA]" : "");
    }
}
