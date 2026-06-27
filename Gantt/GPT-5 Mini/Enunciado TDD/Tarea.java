package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Tarea {
    private final String id;
    private String nombre;
    private int duracion;
    private final List<Tarea> predecesores = new ArrayList<>();
    private final List<Tarea> sucesores = new ArrayList<>();
    // ES: inicio más temprano
    private int es = 0;
    // LS: inicio más tardío
    private int ls = 0;

    public Tarea(String id, String nombre, int duracion) {
        this.id = id;
        this.nombre = nombre;
        this.duracion = duracion;
    }

    public Tarea(String id) {
        this(id, null, 0);
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public List<Tarea> getPredecesores() {
        return predecesores;
    }

    public List<Tarea> getSucesores() {
        return sucesores;
    }

    public void addPredecesor(Tarea t) {
        if (!predecesores.contains(t)) {
            predecesores.add(t);
        }
    }

    public void addSucesor(Tarea t) {
        if (!sucesores.contains(t)) {
            sucesores.add(t);
        }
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarea tarea = (Tarea) o;
        return duracion == tarea.duracion &&
                Objects.equals(nombre, tarea.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, duracion);
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", duracion=" + duracion +
                ", ES=" + es +
                ", LS=" + ls +
                '}';
    }
}

