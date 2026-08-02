public class Director {
    private final SandwichBuilder builder;

    public Director(SandwichBuilder builder) {
        this.builder = builder;
    }

    public Sandwich construirSandwich(SandwichType tipo) {
        SandwichBuilder b = baseBuilder();
        switch (tipo) {
            case CLASICO:
                return b.conPan(new Pan("Brioche", 100))
                        .conAderezo(new Aderezo("Mayonesa", 20))
                        .conPrincipal(new Principal("Ternera", 300))
                        .conAdicional(new Adicional("Tomate", 80));
            case VEGETARIANO:
                return b.conPan(new Pan("Con semillas", 120))
                        .conPrincipal(new Principal("Provoleta", 200))
                        .conAdicional(new Adicional("Berenjenas", 100));
            case VEGANO:
                return b.conPan(new Pan("Integral", 100))
                        .conAderezo(new Aderezo("Salsa criolla", 20))
                        .conPrincipal(new Principal("Milanesa de girgolas", 500));
            case SIN_TACC:
                return b.conPan(new Pan("Chipa", 150))
                        .conAderezo(new Aderezo("Salsa tártara", 18))
                        .conPrincipal(new Principal("Pollo", 250))
                        .conAdicional(new Adicional("Verduras grilladas", 200));
            default:
                return b;
        }
    }
    
    private SandwichBuilder baseBuilder() {
        SandwichBuilder b = new SandwichBuilder();
        if (this.builder != null) {
            if (this.builder.pan != null) b.pan = this.builder.pan;
            if (this.builder.aderezo != null) b.aderezo = this.builder.aderezo;
            if (this.builder.principal != null) b.principal = this.builder.principal;
            if (this.builder.adicional != null) b.adicional = this.builder.adicional;
        }
        return b;
    }
}

