public class Sandwich {
    protected Ingrediente pan;
    protected Ingrediente aderezo;
    protected Ingrediente principal;
    protected Ingrediente adicional;

    public Sandwich() {}

    public Ingrediente getPan() { return pan; }
    public Ingrediente getAderezo() { return aderezo; }
    public Ingrediente getPrincipal() { return principal; }
    public Ingrediente getAdicional() { return adicional; }

    public double getPrecio() {
        double total = 0.0;
        if (pan != null) total += pan.getPrecio();
        if (aderezo != null) total += aderezo.getPrecio();
        if (principal != null) total += principal.getPrecio();
        if (adicional != null) total += adicional.getPrecio();
        return total;
    }
}
