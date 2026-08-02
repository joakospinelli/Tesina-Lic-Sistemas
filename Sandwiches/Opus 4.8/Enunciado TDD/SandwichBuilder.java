package sandwicheria;

/**
 * Constructor fluido del sándwich (patrón Builder).
 *
 * <p>Extiende {@link Sandwich} para que el resultado del encadenado pueda
 * asignarse directamente a una variable de tipo {@code Sandwich}, tal como
 * exige el enunciado. Cada método agrega un ingrediente y devuelve el propio
 * builder para poder seguir encadenando.</p>
 */
public class SandwichBuilder extends Sandwich {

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
