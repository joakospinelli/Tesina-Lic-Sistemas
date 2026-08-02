import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sandwich {
    protected Pan pan;
    protected Aderezo aderezo;
    protected Principal principal;
    protected final List<Adicional> adicionales = new ArrayList<>();

    public Sandwich() {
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

    public List<Adicional> getAdicionales() {
        return Collections.unmodifiableList(adicionales);
    }

    public double getPrecio() {
        double total = 0.0;
        if (pan != null) total += pan.getPrecio();
        if (aderezo != null) total += aderezo.getPrecio();
        if (principal != null) total += principal.getPrecio();
        for (Adicional a : adicionales) {
            if (a != null) total += a.getPrecio();
        }
        return total;
    }
}

