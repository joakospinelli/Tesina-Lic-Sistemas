package topografia;

import java.util.Objects;

/**
 * Topografía compuesta por cuatro partes (los cuatro cuadrantes de la región cuadrada),
 * cada una de las cuales es a su vez una {@link Topografia}.
 *
 * <p>La proporción de agua es la suma de la proporción de agua de sus cuatro partes
 * dividida por 4.
 *
 * <p>La igualdad es estructural: dos topografías mixtas son iguales sólo si sus cuatro
 * cuadrantes son, respectivamente, iguales (comparación recursiva generada por el
 * {@code record}). Esto captura la idea de "misma disposición de sus partes".
 */
public record TopografiaMixta(Topografia noroeste, Topografia noreste,
                              Topografia sudoeste, Topografia sudeste)
        implements Topografia {

    private static final int PARTES = 4;

    /** Valida que ninguno de los cuatro cuadrantes sea nulo. */
    public TopografiaMixta {
        Objects.requireNonNull(noroeste, "El cuadrante noroeste no puede ser nulo");
        Objects.requireNonNull(noreste, "El cuadrante noreste no puede ser nulo");
        Objects.requireNonNull(sudoeste, "El cuadrante sudoeste no puede ser nulo");
        Objects.requireNonNull(sudeste, "El cuadrante sudeste no puede ser nulo");
    }

    @Override
    public double proporcionDeAgua() {
        double suma = noroeste.proporcionDeAgua()
                + noreste.proporcionDeAgua()
                + sudoeste.proporcionDeAgua()
                + sudeste.proporcionDeAgua();
        return suma / PARTES;
    }
}
