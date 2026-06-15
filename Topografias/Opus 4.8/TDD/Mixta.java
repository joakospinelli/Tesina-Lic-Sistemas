public class Mixta implements Componente {

    private final Componente[] componentes;

    public Mixta(Componente c1, Componente c2, Componente c3, Componente c4) {
        this.componentes = new Componente[] { c1, c2, c3, c4 };
    }

    @Override
    public double getProporcionAgua() {
        double total = 0;
        for (Componente componente : componentes) {
            total += componente.getProporcionAgua();
        }
        return total / componentes.length;
    }

    @Override
    public boolean esIgualA(Componente otro) {
        if (!(otro instanceof Mixta)) {
            return false;
        }
        Mixta otraMixta = (Mixta) otro;
        for (int i = 0; i < componentes.length; i++) {
            if (!componentes[i].esIgualA(otraMixta.componentes[i])) {
                return false;
            }
        }
        return true;
    }
}
