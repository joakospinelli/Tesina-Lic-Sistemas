package topografia;

/**
 * Topografía formada íntegramente por agua. Su proporción de agua es 1.
 */
public final class Agua extends Topografia {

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
        return Agua.class.hashCode();
    }

    @Override
    public String toString() {
        return "Agua";
    }
}
