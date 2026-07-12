public class SandwichBuilder extends Sandwich {

    public SandwichBuilder() {
        super();
    }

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

    public Sandwich build() {
        // As builder extends Sandwich, we can return this or a copy.
        Sandwich s = new Sandwich();
        s.pan = this.pan;
        s.aderezo = this.aderezo;
        s.principal = this.principal;
        s.adicional = this.adicional;
        return s;
    }
}
