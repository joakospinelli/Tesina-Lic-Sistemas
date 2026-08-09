import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa una actividad del proyecto con una duracion y un conjunto de
 * tareas predecesoras (dependencias).
 *
 * Los valores ES (inicio mas temprano) y LS (inicio mas tardio) son calculados
 * por la clase {@link Proyecto} al aplicar el Metodo de la Ruta Critica.
 *
 * El nombre y la duracion son mutables para permitir la resolucion de "proxies"
 * durante la carga desde CSV: una tarea puede ser referenciada como ancestro
 * antes de ser definida, creandose una tarea temporal que luego se completa
 * manteniendo la misma referencia.
 */
public class Tarea {

    private String nombre;
    private int duracion;
    private final List<Tarea> dependencias = new ArrayList<>();

    private int es;
    private int ls;

    public Tarea(String nombre, int duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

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

    public int getES() {
        return es;
    }

    public int getLS() {
        return ls;
    }

    void setNombre(String nombre) {
        this.nombre = nombre;
    }

    void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    void setES(int es) {
        this.es = es;
    }

    void setLS(int ls) {
        this.ls = ls;
    }

    /**
     * Dos tareas son iguales si comparten nombre y duracion. Esto permite
     * comparar tareas cargadas desde CSV contra tareas creadas a mano.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Tarea)) {
            return false;
        }
        Tarea other = (Tarea) o;
        return duracion == other.duracion && Objects.equals(nombre, other.nombre);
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
