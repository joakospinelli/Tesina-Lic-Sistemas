public class SandwichBuilder implements Sandwich {

    private Pan pan;
    private Aderezo aderezo;
    private Principal principal;
    private Adicional adicional;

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

    @Override
    public int getPrecio() {
        int precio = 0;
        if (pan != null) {
            precio += pan.getPrecio();
        }
        if (aderezo != null) {
            precio += aderezo.getPrecio();
        }
        if (principal != null) {
            precio += principal.getPrecio();
        }
        if (adicional != null) {
            precio += adicional.getPrecio();
        }
        return precio;
    }
}
