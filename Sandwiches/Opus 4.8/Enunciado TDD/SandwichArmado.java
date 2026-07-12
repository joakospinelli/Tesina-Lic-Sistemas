package sandwich;

import sandwich.componentes.Adicional;
import sandwich.componentes.Aderezo;
import sandwich.componentes.Pan;
import sandwich.componentes.Principal;

/**
 * Producto final inmutable creado por {@link SandwichBuilder#build()}.
 *
 * <p>Cualquier componente puede ser {@code null} (categorías opcionales o aún no
 * asignadas). El precio suma únicamente los componentes presentes.</p>
 */
public final class SandwichArmado implements Sandwich {

    private final Pan pan;
    private final Aderezo aderezo;
    private final Principal principal;
    private final Adicional adicional;

    SandwichArmado(Pan pan, Aderezo aderezo, Principal principal, Adicional adicional) {
        this.pan = pan;
        this.aderezo = aderezo;
        this.principal = principal;
        this.adicional = adicional;
    }

    @Override
    public int getPrecio() {
        return precioDe(pan)
                + precioDe(aderezo)
                + precioDe(principal)
                + precioDe(adicional);
    }

    private static int precioDe(sandwich.componentes.Componente componente) {
        return componente == null ? 0 : componente.getPrecio();
    }
}
