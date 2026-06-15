package topografia;

import java.util.List;
import java.util.Objects;

/**
 * Topografía mixta formada por exactamente 4 sub-topografías.
 *
 * <p>La proporción de agua es la suma de las proporciones de sus 4 componentes
 * dividida por 4. Como cada componente está en [0, 1], el resultado también
 * queda garantizado en [0, 1].</p>
 */
public final class TopografiaCompuesta implements Topografia {

    /** Cantidad fija de partes que componen una topografía mixta. */
    public static final int CANTIDAD_DE_PARTES = 4;

    private final List<Topografia> partes;

    /**
     * Crea una topografía compuesta a partir de sus 4 partes.
     *
     * @param noroeste parte superior izquierda
     * @param noreste  parte superior derecha
     * @param sureste  parte inferior derecha
     * @param suroeste parte inferior izquierda
     * @throws NullPointerException si alguna parte es {@code null}
     */
    public TopografiaCompuesta(Topografia noroeste, Topografia noreste,
                               Topografia sureste, Topografia suroeste) {
        this(List.of(
                Objects.requireNonNull(noroeste, "noroeste no puede ser null"),
                Objects.requireNonNull(noreste, "noreste no puede ser null"),
                Objects.requireNonNull(sureste, "sureste no puede ser null"),
                Objects.requireNonNull(suroeste, "suroeste no puede ser null")));
    }

    /**
     * Crea una topografía compuesta a partir de una lista de exactamente 4 partes.
     *
     * @param partes lista con las 4 sub-topografías
     * @throws NullPointerException     si la lista o alguna parte es {@code null}
     * @throws IllegalArgumentException si la lista no tiene exactamente 4 partes
     */
    public TopografiaCompuesta(List<Topografia> partes) {
        Objects.requireNonNull(partes, "partes no puede ser null");
        if (partes.size() != CANTIDAD_DE_PARTES) {
            throw new IllegalArgumentException(
                    "Una topografía compuesta debe tener exactamente "
                            + CANTIDAD_DE_PARTES + " partes, pero se recibieron "
                            + partes.size());
        }
        // Copia defensiva e inmutable; valida que no haya elementos null.
        this.partes = List.copyOf(partes);
    }

    @Override
    public double proporcionDeAgua() {
        double suma = 0.0;
        for (Topografia parte : partes) {
            suma += parte.proporcionDeAgua();
        }
        return suma / CANTIDAD_DE_PARTES;
    }

    /** @return las 4 partes que componen esta topografía (lista inmutable). */
    public List<Topografia> partes() {
        return partes;
    }

    @Override
    public String toString() {
        return "Compuesta" + partes;
    }
}
