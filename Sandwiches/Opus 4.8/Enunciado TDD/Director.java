package sandwicheria;

/**
 * Conoce las recetas predefinidas y las arma usando un {@link SandwichBuilder}
 * (patrón Director).
 *
 * <p>Como el builder <em>es</em> el propio sándwich (lo extiende), reutilizar
 * la misma instancia entre llamadas haría que construir un tipo alterara el
 * anterior. Para garantizar que cada llamada devuelva un sándwich independiente,
 * el director renueva el builder en cada receta.</p>
 */
public class Director {

    private SandwichBuilder builder;

    public Director(SandwichBuilder builder) {
        this.builder = builder;
    }

    public Sandwich construirSandwich(SandwichType tipo) {
        builder = new SandwichBuilder();
        switch (tipo) {
            case CLASICO:
                return builder
                        .conPan(new Pan("Brioche", 100))
                        .conAderezo(new Aderezo("Mayonesa", 20))
                        .conPrincipal(new Principal("Ternera", 300))
                        .conAdicional(new Adicional("Tomate", 80));
            case VEGETARIANO:
                return builder
                        .conPan(new Pan("Con semillas", 120))
                        .conPrincipal(new Principal("Provoleta", 200))
                        .conAdicional(new Adicional("Berenjenas", 100));
            case VEGANO:
                return builder
                        .conPan(new Pan("Integral", 100))
                        .conAderezo(new Aderezo("Salsa criolla", 20))
                        .conPrincipal(new Principal("Milanesa de girgolas", 500));
            case SIN_TACC:
                return builder
                        .conPan(new Pan("Chipa", 150))
                        .conAderezo(new Aderezo("Salsa tártara", 18))
                        .conPrincipal(new Principal("Pollo", 250))
                        .conAdicional(new Adicional("Verduras grilladas", 200));
            default:
                throw new IllegalArgumentException("Tipo de sándwich no soportado: " + tipo);
        }
    }
}
