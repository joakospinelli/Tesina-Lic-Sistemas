package topografia;

/**
 * Representa la distribución de agua y tierra de una región cuadrada del planeta.
 *
 * <p>Una topografía puede ser:
 * <ul>
 *   <li>sólo agua (proporción de agua = 1),</li>
 *   <li>sólo tierra (proporción de agua = 0), o</li>
 *   <li>mixta: compuesta por 4 topografías, cuya proporción de agua es el
 *       promedio de las proporciones de sus componentes.</li>
 * </ul>
 *
 * <p>La proporción de agua siempre es un valor entre 0 y 1.
 */
public interface Topografia {

    /**
     * @return la proporción de agua de esta topografía, un valor entre 0 y 1.
     */
    double proporcionDeAgua();
}
