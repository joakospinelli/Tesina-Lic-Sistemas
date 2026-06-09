package com.evaluacion.llm.poo;

public final class Agua extends Topografia {
    public Agua() {}

    @Override
    public double proporcionAgua() {
        return 1.0;
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Agua;
    }

    @Override
    public int hashCode() {
        return 1231; // arbitrary constant
    }

    @Override
    public String toString() {
        return "Agua";
    }
}
