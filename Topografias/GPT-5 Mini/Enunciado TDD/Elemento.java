package main.java.main.java.com.exercise;

public interface Elemento {
    /**
     * Devuelve la proporción de agua del elemento (0.0 a 1.0).
     */
    double getProporcionAgua();

    /**
     * Comprueba igualdad estructural según el enunciado.
     */
    boolean esIgualA(Object obj);
}
