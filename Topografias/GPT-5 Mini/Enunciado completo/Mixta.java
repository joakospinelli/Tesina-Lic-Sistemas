 
import java.util.Arrays;
import java.util.Objects;

/**
 * Topografía mixta formada por 4 sub-partes (ordenadas).
 */
public final class Mixta extends Topografia {
    private final Topografia[] partes; // length must be 4

    public Mixta(Topografia p0, Topografia p1, Topografia p2, Topografia p3) {
        Objects.requireNonNull(p0);
        Objects.requireNonNull(p1);
        Objects.requireNonNull(p2);
        Objects.requireNonNull(p3);
        this.partes = new Topografia[] { p0, p1, p2, p3 };
    }

    public Mixta(Topografia[] partes) {
        if (partes == null || partes.length != 4) {
            throw new IllegalArgumentException("Se requieren exactamente 4 partes");
        }
        for (Topografia t : partes) {
            Objects.requireNonNull(t);
        }
        this.partes = Arrays.copyOf(partes, 4);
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
        // igualdad estructural: cada parte en la misma posición debe ser igual
        for (int i = 0; i < 4; i++) {
            if (!this.partes[i].equals(other.partes[i])) return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(partes);
    }

    @Override
    public String toString() {
        return "Mixta(" + partes[0] + "," + partes[1] + "," + partes[2] + "," + partes[3] + ")";
    }
}
