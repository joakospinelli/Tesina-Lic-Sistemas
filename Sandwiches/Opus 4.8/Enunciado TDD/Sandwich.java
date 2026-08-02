package sandwicheria;

/**
 * Producto final. Puede llevar pan, aderezo (opcional), principal y
 * adicional (opcional). El precio es la suma de los ingredientes presentes;
 * los ausentes ({@code null}) no suman.
 *
 * <p>Los campos son {@code protected} para que {@link SandwichBuilder}, que
 * extiende esta clase, pueda completarlos de forma fluida.</p>
 */
public class Sandwich {

    protected Pan pan;
    protected Aderezo aderezo;
    protected Principal principal;
    protected Adicional adicional;

    public int getPrecio() {
        int total = 0;
        if (pan != null) {
            total += pan.getPrecio();
        }
        if (aderezo != null) {
            total += aderezo.getPrecio();
        }
        if (principal != null) {
            total += principal.getPrecio();
        }
        if (adicional != null) {
            total += adicional.getPrecio();
        }
        return total;
    }

    public Pan getPan() {
        return pan;
    }

    public Aderezo getAderezo() {
        return aderezo;
    }

    public Principal getPrincipal() {
        return principal;
    }

    public Adicional getAdicional() {
        return adicional;
    }
}
