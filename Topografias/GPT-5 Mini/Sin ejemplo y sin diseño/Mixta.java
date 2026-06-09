import java.util.Objects;

public final class Mixta implements Topografia {
    private final Topografia[] partes; // length 4
    /**
     * Crea una topografía mixta a partir de cuatro componentes.
     * @param a primera porción (puede ser Agua, Tierra o Mixta)
     * @param b segunda porción
     * @param c tercera porción
     * @param d cuarta porción
     */
    public Mixta(Topografia a, Topografia b, Topografia c, Topografia d) {
        Objects.requireNonNull(a, "a no puede ser null");
        Objects.requireNonNull(b, "b no puede ser null");
        Objects.requireNonNull(c, "c no puede ser null");
        Objects.requireNonNull(d, "d no puede ser null");
        this.partes = new Topografia[] { a, b, c, d };
    }
    @Override
    public double proporcionAgua() {
        double suma = 0.0;
        for (Topografia t : partes) {
            suma += t.proporcionAgua();
        }
        return suma / 4.0;
    }
    @Override
    public String toString() {
        return String.format("Mixta[%s, %s, %s, %s]", partes[0], partes[1], partes[2], partes[3]);
