public class Agua implements Componente {

    @Override
    public double getProporcionAgua() {
        return 1;
    }

    @Override
    public boolean esIgualA(Componente otro) {
        return otro instanceof Agua;
    }
}
