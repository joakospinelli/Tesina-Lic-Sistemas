package topografia;

/**
 * Representa la distribución de agua y tierra de una región cuadrada del planeta.
 *
 * <p>Una topografía puede ser:
 * <ul>
 *   <li>{@link Agua}: la región es únicamente agua (proporción de agua = 1).</li>
 *   <li>{@link Tierra}: la región es únicamente tierra (proporción de agua = 0).</li>
 *   <li>{@link TopografiaMixta}: la región se descompone en 4 partes (cuadrantes),
 *       cada una de las cuales es a su vez una topografía. La proporción de agua es
 *       el promedio de la proporción de agua de sus 4 partes.</li>
 * </ul>
 *
 * <p>Dos topografías son iguales si tienen exactamente la misma composición: la misma
 * proporción de agua y tierra y, para las mixtas, la misma disposición de sus partes.
 * Esto se implementa como igualdad estructural (ver {@code equals} de cada variante),
 * por lo que, por ejemplo, una región mixta compuesta por 4 partes de agua NO es igual
 * a una región de sólo agua: su composición (mixta vs. pura) es distinta.
 */
public sealed interface Topografia permits Agua, Tierra, TopografiaMixta {

    /**
     * @return la proporción de agua de la topografía, un valor en el rango [0, 1].
     */
    double proporcionDeAgua();

    /** @return una topografía formada únicamente por agua. */
    static Topografia agua() {
        return new Agua();
    }

    /** @return una topografía formada únicamente por tierra. */
    static Topografia tierra() {
        return new Tierra();
    }

    /**
     * Crea una topografía mixta a partir de sus cuatro cuadrantes.
     *
     * @param noroeste cuadrante noroeste
     * @param noreste  cuadrante noreste
     * @param sudoeste cuadrante sudoeste
     * @param sudeste  cuadrante sudeste
     * @return la topografía mixta correspondiente
     */
    static Topografia mixta(Topografia noroeste, Topografia noreste,
                            Topografia sudoeste, Topografia sudeste) {
        return new TopografiaMixta(noroeste, noreste, sudoeste, sudeste);
    }
}
