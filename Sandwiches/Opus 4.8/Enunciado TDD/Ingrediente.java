package sandwicheria;

/**
 * Clase base común a todos los ingredientes. Al compartir {@code nombre} y
 * {@code precio}, se extrae aquí para evitar duplicación (herencia).
 */
public abstract class Ingrediente {

    private final String nombre;
    private final int precio;

    protected Ingrediente(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ")";
    }
}
