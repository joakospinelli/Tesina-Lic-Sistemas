import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa una tarea de un proyecto dentro del Metodo del Camino Critico (CPM).
 *
 * Cada tarea tiene un nombre, una duracion y una lista de tareas de las que
 * depende (predecesoras). Los valores de inicio temprano (ES) e inicio tardio
 * (LS) son calculados por el {@link Proyecto} al que pertenece la tarea.
 */
public class Tarea {
    private final String nombre;
    private final int duracion;
    private final List<Tarea> dependencias = new ArrayList<>();

    private int es; // Early Start: inicio mas temprano posible.
    private int ls; // Late Start: inicio mas tardio posible sin atrasar el proyecto.

    public Tarea(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    /** Agrega una tarea predecesora de la cual depende esta tarea. */
    public void addDependencia(Tarea tarea) {
        dependencias.add(tarea);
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

    public int getES() {
        return es;
    }

    public void setES(int es) {
        this.es = es;
    }

    public int getLS() {
        return ls;
    }

    public void setLS(int ls) {
        this.ls = ls;
    }

    /** Fin temprano: ES + duracion. */
    public int getEF() {
        return es + duracion;
    }

    /** Fin tardio: LS + duracion. */
    public int getLF() {
        return ls + duracion;
    }

    /** Una tarea es critica cuando no tiene holgura (ES == LS). */
    public boolean esCritica() {
        return es == ls;
    }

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
        return nombre + "(" + duracion + ")";
    }
}
