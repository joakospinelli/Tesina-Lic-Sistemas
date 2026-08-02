public class SandwichBuilder extends Sandwich {

    public SandwichBuilder conPan(Pan pan) {
        setPan(pan);
        return this;
    }

    public SandwichBuilder conAderezo(Aderezo aderezo) {
        setAderezo(aderezo);
        return this;
    }

    public SandwichBuilder conPrincipal(Principal principal) {
        setPrincipal(principal);
        return this;
    }

    public SandwichBuilder conAdicional(Adicional adicional) {
        setAdicional(adicional);
        return this;
    }
}
