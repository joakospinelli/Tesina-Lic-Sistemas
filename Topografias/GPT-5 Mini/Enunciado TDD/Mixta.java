package main.java.main.java.com.exercise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Mixta implements Elemento {
    private final List<Elemento> componentes;

    public Mixta(List<Elemento> componentes) {
        if (componentes == null) {
            throw new IllegalArgumentException("componentes no puede ser null");
        }
        this.componentes = Collections.unmodifiableList(new ArrayList<>(componentes));
    }

    public Mixta(Elemento... componentes) {
        this(java.util.Arrays.asList(componentes));
    }

    public List<Elemento> getComponentes() {
        return componentes;
    }

    @Override
    public double getProporcionAgua() {
        double producto = 1.0;
        for (Elemento e : componentes) {
            producto *= e.getProporcionAgua();
        }
        return producto;
    }

    @Override
    public boolean esIgualA(Object obj) {
        if (!(obj instanceof Mixta)) return false;
        Mixta other = (Mixta) obj;
        if (this.componentes.size() != other.componentes.size()) return false;
        for (int i = 0; i < componentes.size(); i++) {
            Elemento a = this.componentes.get(i);
            Elemento b = other.componentes.get(i);
            if (!a.esIgualA(b)) return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        return esIgualA(obj);
    }

    @Override
    public int hashCode() {
        // Hash based on component types and their order to be consistent with esIgualA
        return Objects.hash(componentes.stream().map(Object::getClass).toArray());
    }

    @Override
    public String toString() {
        return "Mixta" + componentes.toString();
    }
}
