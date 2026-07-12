public class SandwichBuilder extends Sandwich {
    public SandwichBuilder conPan(Ingrediente pan) {
        this.pan = pan;
        return this;
    }

    public SandwichBuilder conAderezo(Ingrediente aderezo) {
        this.aderezo = aderezo;
        return this;
    }

    public SandwichBuilder conPrincipal(Ingrediente principal) {
        this.principal = principal;
        return this;
    }

    public SandwichBuilder conAdicional(Ingrediente adicional) {
        this.adicional = adicional;
        return this;
    }
}
