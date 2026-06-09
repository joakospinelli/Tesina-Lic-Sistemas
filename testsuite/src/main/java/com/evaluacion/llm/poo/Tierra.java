package com.evaluacion.llm.poo;

public final class Tierra extends Topografia {
    public Tierra() {}

    @Override
    public double proporcionAgua() {
        return 0.0;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Tierra;
    }

    @Override
    public int hashCode() {
        return 7919; // arbitrary constant
    }

    @Override
    public String toString() {
        return "Tierra";
    }
}
