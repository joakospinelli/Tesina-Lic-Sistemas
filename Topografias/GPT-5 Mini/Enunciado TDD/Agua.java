package main.java.main.java.com.exercise;

public final class Agua implements Elemento {
    public Agua() {}

    @Override
    public double getProporcionAgua() {
        return 1.0;
    }

    @Override
    public boolean esIgualA(Object obj) {
        return obj instanceof Agua;
    }

    @Override
    public boolean equals(Object obj) {
        return esIgualA(obj);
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
