import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Tarea {
    private final String nombre;
    private final int duracion;
    private final List<Tarea> predecesores = new ArrayList<>();
    private final List<Tarea> sucesores = new ArrayList<>();
    private Integer es = null;
    private Integer ls = null;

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
        if (!predecesores.contains(t)) {
            predecesores.add(t);
        }
        if (!t.sucesores.contains(this)) {
            t.sucesores.add(this);
        }
    }

    // Package-private setters used by Proyecto when computing tiempos
    void setES(int valor) {
        this.es = valor;
    }

    void setLS(int valor) {
        this.ls = valor;
    }

    public int getES() {
        return es == null ? 0 : es;
    }

    public int getLS() {
        return ls == null ? 0 : ls;
    }

    public List<Tarea> getPredecesores() {
        return List.copyOf(predecesores);
    }

    public List<Tarea> getSucesores() {
        return List.copyOf(sucesores);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarea tarea = (Tarea) o;
        return duracion == tarea.duracion && Objects.equals(nombre, tarea.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, duracion);
    }

    @Override
    public String toString() {
        return "Tarea{" + nombre + "," + duracion + "}";
    }
}

