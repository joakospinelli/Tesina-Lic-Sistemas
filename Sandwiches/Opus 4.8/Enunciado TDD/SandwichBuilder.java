package sandwich;

import sandwich.componentes.Adicional;
import sandwich.componentes.Aderezo;
import sandwich.componentes.Componente;
import sandwich.componentes.Pan;
import sandwich.componentes.Principal;

/**
 * Constructor fluido del sándwich (patrón <em>Builder</em>).
 *
 * <p>Permite encadenar la configuración de cada categoría. El builder es en sí
 * mismo un {@link Sandwich}: el resultado del encadenado se puede usar
 * directamente como producto, y su {@link #getPrecio()} suma únicamente los
 * componentes efectivamente asignados. También expone {@link #build()} para
 * obtener una instantánea inmutable del producto.</p>
 */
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

    /** Reinicia la configuración para reutilizar el mismo builder. */
    public SandwichBuilder reset() {
        this.pan = null;
        this.aderezo = null;
        this.principal = null;
        this.adicional = null;
        return this;
    }

    /** Instantánea inmutable e independiente del producto configurado. */
    public Sandwich build() {
        return new SandwichArmado(pan, aderezo, principal, adicional);
    }

    @Override
    public int getPrecio() {
        return precioDe(pan)
                + precioDe(aderezo)
                + precioDe(principal)
                + precioDe(adicional);
    }

    private static int precioDe(Componente componente) {
        return componente == null ? 0 : componente.getPrecio();
    }
}
