package com.evaluacion.llm.poo;

/**
 * Topografía formada únicamente por tierra. Su proporción de agua es 0.
 *
 * <p>Es inmutable y sin estado, por lo que todas las instancias de {@code Tierra}
 * son equivalentes entre sí.</p>
 */
public final class Tierra extends Topografia {

    @Override
    public double proporcionDeAgua() {
        return 0.0;
    }

    @Override
    public boolean equals(Object otra) {
        return otra instanceof Tierra;
    }

    @Override
    public int hashCode() {
        return Tierra.class.hashCode();
    }

    @Override
    public String toString() {
        return "Tierra";
    }
}
