package topografia;

import java.util.Objects;

/**
 * Topografía compuesta por 4 partes (cuadrantes), cada una de las cuales es a su
 * vez una {@link Topografia} (sólo agua, sólo tierra u otra topografía mixta).
 *
 * <p>La proporción de agua de una topografía compuesta es la suma de las
 * proporciones de agua de sus 4 componentes dividida por 4, es decir, el
 * promedio. Como cada componente tiene una proporción entre 0 y 1, el promedio
 * también queda garantizado entre 0 y 1.
 */
public final class TopografiaMixta implements Topografia {

    private static final int CANTIDAD_DE_PARTES = 4;

    private final Topografia noroeste;
    private final Topografia noreste;
    private final Topografia sudoeste;
    private final Topografia sudeste;

    /**
     * Crea una topografía mixta a partir de sus 4 cuadrantes.
     *
     * @throws NullPointerException si alguno de los cuadrantes es {@code null}.
     */
    public TopografiaMixta(Topografia noroeste, Topografia noreste,
                           Topografia sudoeste, Topografia sudeste) {
        this.noroeste = Objects.requireNonNull(noroeste, "noroeste no puede ser null");
        this.noreste = Objects.requireNonNull(noreste, "noreste no puede ser null");
        this.sudoeste = Objects.requireNonNull(sudoeste, "sudoeste no puede ser null");
        this.sudeste = Objects.requireNonNull(sudeste, "sudeste no puede ser null");
    }

    @Override
    public double proporcionDeAgua() {
        double suma = noroeste.proporcionDeAgua()
                + noreste.proporcionDeAgua()
                + sudoeste.proporcionDeAgua()
                + sudeste.proporcionDeAgua();
        return suma / CANTIDAD_DE_PARTES;
    }

    @Override
    public String toString() {
        return "Mixta(" + noroeste + ", " + noreste + ", " + sudoeste + ", " + sudeste + ")";
    }
}
