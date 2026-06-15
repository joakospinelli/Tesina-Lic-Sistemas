package topografia;

/**
 * Representa la distribución de agua y tierra de una región cuadrada del planeta.
 *
 * <p>Una topografía puede ser elemental ({@link Agua} o {@link Tierra}) o
 * compuesta ({@link TopografiaCompuesta}), formada por 4 sub-topografías.</p>
 */
public interface Topografia {

    /**
     * Proporción de agua de la región, expresada como un valor entre 0 y 1
     * (ambos inclusive).
     *
     * <ul>
     *   <li>Una topografía sólo agua vale 1.</li>
     *   <li>Una topografía sólo tierra vale 0.</li>
     *   <li>Una topografía compuesta vale el promedio (suma / 4) de sus partes.</li>
     * </ul>
     *
     * @return la proporción de agua, en el rango [0, 1]
     */
    double proporcionDeAgua();
}
