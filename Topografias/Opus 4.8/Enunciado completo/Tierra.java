package topografia;

/**
 * Topografía formada íntegramente por tierra. Su proporción de agua es 0.
 */
public final class Tierra extends Topografia {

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
        return Tierra.class.hashCode();
    }

    @Override
    public String toString() {
        return "Tierra";
    }
}
