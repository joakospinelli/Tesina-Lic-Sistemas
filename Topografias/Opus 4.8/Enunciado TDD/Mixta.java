/**
 * Elemento compuesto formado por cuatro componentes (patrón Composite).
 *
 * <p>Cada componente puede ser {@link Tierra}, {@link Agua} u otra
 * {@code Mixta}, lo que permite construir terrenos de forma recursiva.</p>
 */
public class Mixta implements Componente {

    private final Componente c1;
    private final Componente c2;
    private final Componente c3;
    private final Componente c4;

    public Mixta(Componente c1, Componente c2, Componente c3, Componente c4) {
        this.c1 = c1;
        this.c2 = c2;
        this.c3 = c3;
        this.c4 = c4;
    }

    /**
     * La proporción de agua es el promedio de la de sus cuatro componentes.
     */
    @Override
    public double getProporcionAgua() {
        return (c1.getProporcionAgua()
                + c2.getProporcionAgua()
                + c3.getProporcionAgua()
                + c4.getProporcionAgua()) / 4.0;
    }

    /**
     * Dos {@code Mixta} son iguales si cada uno de sus cuatro componentes, en la
     * misma posición, es igual al componente correspondiente del otro. La
     * comparación se aplica de forma recursiva.
     */
    @Override
    public boolean esIgualA(Componente otro) {
        if (!(otro instanceof Mixta)) {
            return false;
        }
        Mixta otra = (Mixta) otro;
        return c1.esIgualA(otra.c1)
                && c2.esIgualA(otra.c2)
                && c3.esIgualA(otra.c3)
                && c4.esIgualA(otra.c4);
    }
}
