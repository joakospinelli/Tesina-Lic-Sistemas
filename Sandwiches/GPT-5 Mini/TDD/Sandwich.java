public class Sandwich {
    protected Pan pan;
    protected Aderezo aderezo;
    protected Principal principal;
    protected Adicional adicional;

    public Sandwich() {}

    public Sandwich(Pan pan, Aderezo aderezo, Principal principal, Adicional adicional) {
        this.pan = pan;
        this.aderezo = aderezo;
        this.principal = principal;
        this.adicional = adicional;
    }

    public int getPrecio() {
        int total = 0;
        if (pan != null) total += pan.getPrecio();
        if (aderezo != null) total += aderezo.getPrecio();
        if (principal != null) total += principal.getPrecio();
        if (adicional != null) total += adicional.getPrecio();
        return total;
    }
}

