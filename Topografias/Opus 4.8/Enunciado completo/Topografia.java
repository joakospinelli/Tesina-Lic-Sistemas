package topografia;

/**
 * Representa la distribución de agua y tierra de una región cuadrada del planeta.
 *
 * <p>Una topografía puede ser:
 * <ul>
 *   <li>{@link Agua}: la región es completamente agua (proporción de agua = 1).</li>
 *   <li>{@link Tierra}: la región es completamente tierra (proporción de agua = 0).</li>
 *   <li>{@link Mixta}: la región se descompone en 4 partes (cada una a su vez una
 *       Topografía), y su proporción de agua es el promedio de las 4 partes.</li>
 * </ul>
 *
 * <p>Se aplica el patrón Composite: {@code Mixta} es el nodo compuesto y
 * {@code Agua}/{@code Tierra} son las hojas. Como la estructura es inmutable,
 * el mismo objeto puede compartirse con seguridad entre varias topografías.
 */
public abstract class Topografia {

    /**
     * @return la proporción de agua de la región, un valor entre 0 y 1 (inclusive).
     */
    public abstract double proporcionAgua();

    /**
     * @return la proporción de tierra de la región, un valor entre 0 y 1 (inclusive).
     *         Es siempre el complemento de la proporción de agua.
     */
    public double proporcionTierra() {
        return 1.0 - proporcionAgua();
    }

    /**
     * Dos topografías son iguales si tienen exactamente la misma composición:
     * las hojas coinciden en tipo (agua/tierra) y las mixtas coinciden además en
     * la disposición de sus 4 partes.
     */
    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}
