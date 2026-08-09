import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa una tarea (actividad) de un proyecto dentro del método de la
 * ruta crítica (CPM).
 *
 * Cada tarea tiene un nombre, una duración y una lista de dependencias
 * (sus predecesoras: tareas que deben finalizar antes de que ésta pueda
 * comenzar). El {@link Proyecto} al que pertenece es el encargado de
 * calcular y almacenar en cada tarea su ES (Early Start) y su LS (Late Start).
 */
public class Tarea {

    private String nombre;
    private int duracion;
    private final List<Tarea> dependencias = new ArrayList<>();

    // Calculados por el Proyecto (pasada hacia adelante / hacia atrás).
    private int es;
    private int ls;

    public Tarea(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    /** Agrega una tarea predecesora de la cual ésta depende. */
    public void addDependencia(Tarea predecesora) {
        dependencias.add(predecesora);
    }

    public List<Tarea> getDependencias() {
        return dependencias;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    /** Early Start: momento más temprano en que la tarea puede comenzar. */
    public int getES() {
        return es;
    }

    /** Late Start: momento más tardío en que puede comenzar sin retrasar el proyecto. */
    public int getLS() {
        return ls;
    }

    /** Holgura de la tarea. Si es 0, la tarea es crítica. */
    public int getHolgura() {
        return ls - es;
    }

    // --- Métodos usados internamente por Proyecto / parser CSV ---

    void setES(int es) {
        this.es = es;
    }

    void setLS(int ls) {
        this.ls = ls;
    }

    /** Completa los datos de un proxy creado durante la lectura del CSV. */
    void resolver(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    /**
     * Dos tareas se consideran iguales si comparten nombre y duración.
     * Esto permite comparar el resultado de cargar un CSV contra tareas
     * construidas manualmente en los tests.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tarea)) return false;
        Tarea otra = (Tarea) o;
        return duracion == otra.duracion && Objects.equals(nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, duracion);
    }

    @Override
    public String toString() {
        return nombre + "(" + duracion + ")";
    }
}
