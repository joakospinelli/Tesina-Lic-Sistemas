public class Mixta {
    private final Object[] componentes;

    public Mixta(Object... componentes) {
        this.componentes = componentes.clone();
    }

    public double getProporcionAgua() {
        double prod = 1.0;
        for (Object c : componentes) {
            double p = 0.0;
            if (c instanceof Agua) p = ((Agua)c).getProporcionAgua();
            else if (c instanceof Tierra) p = ((Tierra)c).getProporcionAgua();
            else if (c instanceof Mixta) p = ((Mixta)c).getProporcionAgua();
            prod *= p;
        }
        return prod;
    }

    public boolean esIgualA(Object obj) {
        if (!(obj instanceof Mixta)) return false;
        Mixta other = (Mixta) obj;
        if (this.componentes.length != other.componentes.length) return false;
        for (int i = 0; i < componentes.length; i++) {
            Object a = this.componentes[i];
            Object b = other.componentes[i];
            boolean equal;
            if (a instanceof Mixta) equal = ((Mixta)a).esIgualA(b);
            else if (a instanceof Agua) equal = (b instanceof Agua);
            else if (a instanceof Tierra) equal = (b instanceof Tierra);
            else equal = a.equals(b);
            if (!equal) return false;
        }
        return true;
    }
}
