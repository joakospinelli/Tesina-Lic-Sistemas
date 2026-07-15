package topografia;

import java.util.Objects;

/**
 * Topografía compuesta por 4 partes, cada una a su vez una {@link Topografia}.
 *
 * <p>Las 4 partes se identifican por su posición dentro del cuadrado:
 * superior-izquierda, superior-derecha, inferior-izquierda e inferior-derecha.
 * La proporción de agua es el promedio de las proporciones de sus 4 partes.
 */
public final class Mixta extends Topografia {

    private final Topografia superiorIzquierda;
    private final Topografia superiorDerecha;
    private final Topografia inferiorIzquierda;
    private final Topografia inferiorDerecha;

    /**
     * Crea una topografía mixta a partir de sus 4 partes (en el orden de lectura:
     * arriba-izquierda, arriba-derecha, abajo-izquierda, abajo-derecha).
     *
     * @throws NullPointerException si alguna de las partes es {@code null}.
     */
    public Mixta(Topografia superiorIzquierda,
                 Topografia superiorDerecha,
                 Topografia inferiorIzquierda,
                 Topografia inferiorDerecha) {
        this.superiorIzquierda = Objects.requireNonNull(superiorIzquierda, "superiorIzquierda");
        this.superiorDerecha = Objects.requireNonNull(superiorDerecha, "superiorDerecha");
        this.inferiorIzquierda = Objects.requireNonNull(inferiorIzquierda, "inferiorIzquierda");
        this.inferiorDerecha = Objects.requireNonNull(inferiorDerecha, "inferiorDerecha");
    }

    public Topografia superiorIzquierda() {
        return superiorIzquierda;
    }

    public Topografia superiorDerecha() {
        return superiorDerecha;
    }

    public Topografia inferiorIzquierda() {
        return inferiorIzquierda;
    }

    public Topografia inferiorDerecha() {
        return inferiorDerecha;
    }

    @Override
    public double proporcionAgua() {
        double suma = superiorIzquierda.proporcionAgua()
                + superiorDerecha.proporcionAgua()
                + inferiorIzquierda.proporcionAgua()
                + inferiorDerecha.proporcionAgua();
        return suma / 4.0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mixta)) {
            return false;
        }
        Mixta otra = (Mixta) obj;
        return superiorIzquierda.equals(otra.superiorIzquierda)
                && superiorDerecha.equals(otra.superiorDerecha)
                && inferiorIzquierda.equals(otra.inferiorIzquierda)
                && inferiorDerecha.equals(otra.inferiorDerecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(superiorIzquierda, superiorDerecha,
                inferiorIzquierda, inferiorDerecha);
    }

    @Override
    public String toString() {
        return "Mixta(" + superiorIzquierda + ", " + superiorDerecha + ", "
                + inferiorIzquierda + ", " + inferiorDerecha + ")";
    }
}
