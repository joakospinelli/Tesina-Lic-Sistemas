public class Director {

    private final SandwichBuilder builder;

    public Director(SandwichBuilder builder) {
        this.builder = builder;
    }

    public Sandwich construirSandwich(SandwichType tipo) {
        switch (tipo) {
            case CLASICO:
                return new SandwichBuilder()
                        .conPan(new Brioche())
                        .conAderezo(new Mayonesa())
                        .conPrincipal(new Ternera())
                        .conAdicional(new Tomate());
            case VEGETARIANO:
                return new SandwichBuilder()
                        .conPan(new ConSemillas())
                        .conPrincipal(new Provoleta())
                        .conAdicional(new Berenjenas());
            case VEGANO:
                return new SandwichBuilder()
                        .conPan(new Integral())
                        .conAderezo(new SalsaCriolla())
                        .conPrincipal(new MilanesaDeGirgolas());
            case SIN_TACC:
                return new SandwichBuilder()
                        .conPan(new Chipa())
                        .conAderezo(new SalsaTartara())
                        .conPrincipal(new Pollo())
                        .conAdicional(new VerdurasGrilladas());
            default:
                throw new IllegalArgumentException("Tipo de sandwich no soportado: " + tipo);
        }
    }
}
