public class Director {

    private final SandwichBuilder builder;

    public Director(SandwichBuilder builder) {
        this.builder = builder;
    }

    public SandwichBuilder getBuilder() {
        return builder;
    }

    public Sandwich construirSandwich(SandwichType tipo) {
        return switch (tipo) {
            case CLASICO -> new SandwichBuilder()
                    .conPan(new Pan("Brioche", 100))
                    .conAderezo(new Aderezo("Mayonesa", 20))
                    .conPrincipal(new Principal("Ternera", 300))
                    .conAdicional(new Adicional("Tomate", 80));
            case VEGETARIANO -> new SandwichBuilder()
                    .conPan(new Pan("Con semillas", 120))
                    .conPrincipal(new Principal("Provoleta", 200))
                    .conAdicional(new Adicional("Berenjenas", 100));
            case VEGANO -> new SandwichBuilder()
                    .conPan(new Pan("Integral", 100))
                    .conAderezo(new Aderezo("Salsa criolla", 20))
                    .conPrincipal(new Principal("Milanesa de girgolas", 500));
            case SIN_TACC -> new SandwichBuilder()
                    .conPan(new Pan("Chipa", 150))
                    .conAderezo(new Aderezo("Salsa tártara", 18))
                    .conPrincipal(new Principal("Pollo", 250))
                    .conAdicional(new Adicional("Verduras grilladas", 200));
        };
    }
}
