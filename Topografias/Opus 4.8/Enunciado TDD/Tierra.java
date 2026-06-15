/**
 * Elemento simple que representa terreno seco, sin nada de agua.
 *
 * <p>Su proporción de agua es siempre {@code 0}. Una {@code Tierra} es igual a
 * cualquier otra {@code Tierra} y distinta de cualquier otro tipo de terreno.</p>
 */
public class Tierra implements Componente {

    @Override
    public double getProporcionAgua() {
        return 0.0;
    }

    @Override
    public boolean esIgualA(Componente otro) {
        return otro instanceof Tierra;
    }
}
