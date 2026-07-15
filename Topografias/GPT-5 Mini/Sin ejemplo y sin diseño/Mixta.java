 
import java.util.Arrays;
import java.util.Objects;

/**
 * Representa una topografía mixta con cuatro subpartes, en orden.
 */
public final class Mixta extends Topografia {
    private final Topografia[] partes; // length == 4

    public Mixta(Topografia p0, Topografia p1, Topografia p2, Topografia p3) {
        this.partes = new Topografia[] { p0, p1, p2, p3 };
        for (Topografia t : partes) {
            if (t == null) throw new IllegalArgumentException("Las partes no pueden ser null");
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
        for (int i = 0; i < 4; i++) {
            if (!this.partes[i].equals(other.partes[i])) return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(partes));
    }

    @Override
    public String toString() {
        return "Mixta(" + partes[0] + "," + partes[1] + "," + partes[2] + "," + partes[3] + ")";
    }
}
