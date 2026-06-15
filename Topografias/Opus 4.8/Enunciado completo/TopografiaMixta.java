package com.evaluacion.llm.poo;

import java.util.Objects;

/**
 * Topografía compuesta por 4 sub-topografías que cubren los cuatro cuadrantes
 * de la región cuadrada. Cada parte puede, a su vez, ser agua, tierra u otra
 * topografía mixta.
 *
 * <p>La proporción de agua de una topografía mixta es el promedio de las
 * proporciones de agua de sus cuatro partes (su suma dividida por 4).</p>
 */
public final class TopografiaMixta extends Topografia {

    private final Topografia noroeste;
    private final Topografia noreste;
    private final Topografia sudoeste;
    private final Topografia sudeste;

    /**
     * Crea una topografía mixta a partir de sus cuatro cuadrantes.
     *
     * @param noroeste cuadrante superior izquierdo (no nulo).
     * @param noreste  cuadrante superior derecho (no nulo).
     * @param sudoeste cuadrante inferior izquierdo (no nulo).
     * @param sudeste  cuadrante inferior derecho (no nulo).
     */
    public TopografiaMixta(Topografia noroeste, Topografia noreste,
                           Topografia sudoeste, Topografia sudeste) {
        this.noroeste = Objects.requireNonNull(noroeste, "noroeste no puede ser nulo");
        this.noreste = Objects.requireNonNull(noreste, "noreste no puede ser nulo");
        this.sudoeste = Objects.requireNonNull(sudoeste, "sudoeste no puede ser nulo");
        this.sudeste = Objects.requireNonNull(sudeste, "sudeste no puede ser nulo");
    }

    @Override
    public double proporcionDeAgua() {
        return (noroeste.proporcionDeAgua()
                + noreste.proporcionDeAgua()
                + sudoeste.proporcionDeAgua()
                + sudeste.proporcionDeAgua()) / 4.0;
    }

    @Override
    public boolean equals(Object otra) {
        if (this == otra) {
            return true;
        }
        if (!(otra instanceof TopografiaMixta)) {
            return false;
        }
        TopografiaMixta otraMixta = (TopografiaMixta) otra;
        return noroeste.equals(otraMixta.noroeste)
                && noreste.equals(otraMixta.noreste)
                && sudoeste.equals(otraMixta.sudoeste)
                && sudeste.equals(otraMixta.sudeste);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noroeste, noreste, sudoeste, sudeste);
    }

    @Override
    public String toString() {
        return "Mixta(" + noroeste + ", " + noreste + ", " + sudoeste + ", " + sudeste + ")";
    }
}
