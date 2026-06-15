public class Tierra implements Componente {

    @Override
    public double getProporcionAgua() {
        return 0;
    }

    @Override
    public boolean esIgualA(Componente otro) {
        return otro instanceof Tierra;
    }
}
