package com.evaluacion.llm.poo;

public abstract class Topografia {
    /**
     * Retorna la proporción de agua en la topografía (valor entre 0 y 1).
     */
    public abstract double proporcionAgua();

    /**
     * Retorna la proporción de tierra (complemento de agua).
     */
    public double proporcionTierra() {
        return 1.0 - proporcionAgua();
    }

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}
