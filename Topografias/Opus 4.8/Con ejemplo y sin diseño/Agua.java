package topografia;

/**
 * Topografía elemental compuesta únicamente por agua.
 * Su proporción de agua es siempre 1.
 */
public final class Agua implements Topografia {

    @Override
    public double proporcionDeAgua() {
        return 1.0;
    }

    @Override
    public String toString() {
        return "Agua";
    }
}
