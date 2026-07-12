public class Sandwich {
    protected Ingrediente pan;
    protected Ingrediente aderezo;
    protected Ingrediente principal;
    protected Ingrediente adicional;

    public int getPrecio() {
        int sum = 0;
        if (pan != null) sum += pan.getPrecio();
        if (aderezo != null) sum += aderezo.getPrecio();
        if (principal != null) sum += principal.getPrecio();
        if (adicional != null) sum += adicional.getPrecio();
        return sum;
    }
}
