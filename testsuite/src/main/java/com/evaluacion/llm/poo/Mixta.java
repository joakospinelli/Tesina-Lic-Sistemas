package com.evaluacion.llm.poo;

import java.util.Arrays;
import java.util.Objects;

public final class Mixta extends Topografia {
    private final Topografia[] partes; // orden fijo de 4 partes

    public Mixta(Topografia p0, Topografia p1, Topografia p2, Topografia p3) {
        this.partes = new Topografia[] { Objects.requireNonNull(p0), Objects.requireNonNull(p1),
                Objects.requireNonNull(p2), Objects.requireNonNull(p3) };
    }

    public Mixta(Topografia[] partes) {
        if (partes == null || partes.length != 4) {
            throw new IllegalArgumentException("Se requieren exactamente 4 partes");
        }
        this.partes = new Topografia[4];
        for (int i = 0; i < 4; i++) {
            this.partes[i] = Objects.requireNonNull(partes[i]);
        }
    }

    public Topografia getParte(int index) {
        if (index < 0 || index >= 4) throw new IndexOutOfBoundsException();
        return partes[index];
    }

    @Override
    public double proporcionAgua() {
        double suma = 0.0;
        for (Topografia t : partes) suma += t.proporcionAgua();
        return suma / 4.0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Mixta)) return false;
        Mixta other = (Mixta) obj;
        return Arrays.equals(this.partes, other.partes);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(partes);
    }

    @Override
    public String toString() {
        return "Mixta(" + partes[0] + "," + partes[1] + "," + partes[2] + "," + partes[3] + ")";
    }
}
