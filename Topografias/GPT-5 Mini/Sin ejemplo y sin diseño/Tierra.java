 
import java.util.Objects;

public final class Tierra extends Topografia {
    public Tierra() {}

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
        return Objects.hash("Tierra");
    }

    @Override
    public String toString() {
        return "Tierra";
    }
}
