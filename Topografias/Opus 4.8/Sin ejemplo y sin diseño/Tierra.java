package topografia;

/**
 * Topografía formada únicamente por tierra.
 * Su proporción de agua es siempre 0.
 */
public final class Tierra implements Topografia {

    @Override
    public double proporcionDeAgua() {
        return 0.0;
    }

    @Override
    public String toString() {
        return "Tierra";
    }
}
