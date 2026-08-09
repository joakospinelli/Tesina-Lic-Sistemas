import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Tarea {
    private final String nombre;
    private final int duracion;
    private final List<Tarea> dependencias = new ArrayList<>();

    // valores calculados por Proyecto
    private int es = 0;
    private int ls = 0;

    public Tarea(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracion() {
        return duracion;
    }

    public void addDependencia(Tarea t) {
        if (t == null) return;
        dependencias.add(t);
    }

    public List<Tarea> getDependencias() {
        return Collections.unmodifiableList(dependencias);
    }

    void setES(int es) {
        this.es = es;
    }

    void setLS(int ls) {
        this.ls = ls;
    }

    public int getES() {
        return es;
    }

    public int getLS() {
        return ls;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tarea)) return false;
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
                "nombre='" + nombre + '\'' +
                ", duracion=" + duracion +
                ", ES=" + es +
                ", LS=" + ls +
                '}';
    }
}

