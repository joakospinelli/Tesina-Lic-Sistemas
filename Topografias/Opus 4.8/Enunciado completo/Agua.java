package com.evaluacion.llm.poo;

/**
 * Topografía formada únicamente por agua. Su proporción de agua es 1.
 *
 * <p>Es inmutable y sin estado, por lo que todas las instancias de {@code Agua}
 * son equivalentes entre sí.</p>
 */
public final class Agua extends Topografia {

    @Override
    public double proporcionDeAgua() {
        return 1.0;
    }

    @Override
    public boolean equals(Object otra) {
        return otra instanceof Agua;
    }

    @Override
    public int hashCode() {
        return Agua.class.hashCode();
    }

    @Override
    public String toString() {
        return "Agua";
    }
}
