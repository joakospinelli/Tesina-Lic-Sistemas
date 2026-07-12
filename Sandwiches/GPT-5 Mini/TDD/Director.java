public class Director {
    private SandwichBuilder prototype;

    public Director(SandwichBuilder builder) {
        this.prototype = builder;
    }

    public Sandwich construirSandwich(SandwichType type) {
        SandwichBuilder b = new SandwichBuilder();
        switch (type) {
            case CLASICO:
                return b.conPan(new Brioche())
                        .conAderezo(new Mayonesa())
                        .conPrincipal(new Ternera())
                        .conAdicional(new Tomate());
            case VEGETARIANO:
                return b.conPan(new ConSemillas())
                        .conPrincipal(new Provoleta())
                        .conAdicional(new Berenjenas());
            case VEGANO:
                return b.conPan(new Integral())
                        .conAderezo(new SalsaCriolla())
                        .conPrincipal(new MilanesaDeGirgolas());
            case SIN_TACC:
                return b.conPan(new Chipa())
                        .conAderezo(new SalsaTartara())
                        .conPrincipal(new Pollo())
                        .conAdicional(new VerdurasGrilladas());
            default:
                return b;
        }
    }
}
