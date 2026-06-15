package main.java.main.java.com.exercise;

public final class Tierra implements Elemento {
    public Tierra() {}

    @Override
    public double getProporcionAgua() {
        return 0.0;
    }

    @Override
    public boolean esIgualA(Object obj) {
        return obj instanceof Tierra;
    }

    @Override
    public boolean equals(Object obj) {
        return esIgualA(obj);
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
