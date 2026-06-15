/**
 * Elemento simple que representa agua pura.
 *
 * <p>Su proporción de agua es siempre {@code 1}. Un {@code Agua} es igual a
 * cualquier otra {@code Agua} y distinta de cualquier otro tipo de terreno.</p>
 */
public class Agua implements Componente {

    @Override
    public double getProporcionAgua() {
        return 1.0;
    }

    @Override
    public boolean esIgualA(Componente otro) {
        return otro instanceof Agua;
    }
}
