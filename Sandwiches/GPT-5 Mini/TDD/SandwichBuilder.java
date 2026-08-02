public class SandwichBuilder extends Sandwich {

    public SandwichBuilder() {
        super();
    }

    public SandwichBuilder conPan(Pan pan) {
        this.pan = pan;
        return this;
    }

    public SandwichBuilder conAderezo(Aderezo aderezo) {
        this.aderezo = aderezo;
        return this;
    }

    public SandwichBuilder conPrincipal(Principal principal) {
        this.principal = principal;
        return this;
    }

    public SandwichBuilder conAdicional(Adicional adicional) {
        this.adicional = adicional;
        return this;
    }
}

