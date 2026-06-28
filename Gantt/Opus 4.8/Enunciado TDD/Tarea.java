import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa una tarea de un proyecto dentro del Metodo del Camino Critico (CPM).
 *
 * Cada tarea tiene un nombre, una duracion y una lista de tareas predecesoras
 * (dependencias). Los valores de ES (Early Start) y LS (Late Start) son
 * calculados por la clase {@link Proyecto} al construirse.
 */
public class Tarea {

    private final String nombre;
    private final int duracion;
    private final List<Tarea> dependencias = new ArrayList<>();

    private int es;
    private int ls;

    public Tarea(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    /** Registra una tarea predecesora: esta tarea no puede comenzar hasta que la predecesora finalice. */
    public void addDependencia(Tarea predecesora) {
        dependencias.add(predecesora);
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    public List<Tarea> getDependencias() {
        return dependencias;
    }

    /** Early Start: inicio mas temprano posible de la tarea. */
    public int getES() {
        return es;
    }

    /** Late Start: inicio mas tardio posible sin retrasar el proyecto. */
    public int getLS() {
        return ls;
    }

    void setES(int es) {
        this.es = es;
    }

    void setLS(int ls) {
        this.ls = ls;
    }

    /** Dos tareas son iguales si comparten nombre y duracion. */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tarea)) {
            return false;
        }
        Tarea otra = (Tarea) o;
        return duracion == otra.duracion && Objects.equals(nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, duracion);
    }

    @Override
    public String toString() {
        return nombre + "(d=" + duracion + ", ES=" + es + ", LS=" + ls + ")";
    }
}
