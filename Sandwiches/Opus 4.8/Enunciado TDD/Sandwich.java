package sandwich;

/**
 * Abstracción del producto final.
 *
 * <p>El precio de un sándwich es la suma de los precios de los componentes que
 * lo integran; los componentes ausentes no suman.</p>
 */
public interface Sandwich {
    int getPrecio();
}
