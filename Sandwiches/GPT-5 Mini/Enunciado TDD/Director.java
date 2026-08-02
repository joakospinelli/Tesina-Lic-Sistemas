public class Director {

    public Sandwich construirSandwich(SandwichType tipo) {
        switch (tipo) {
            case CLASICO:
                return new SandwichBuilder()
                        .conPan(new Pan("Blanco", 10.0))
                        .conPrincipal(new Principal("Jamon y Queso", 25.0))
                        .conAderezo(new Aderezo("Mayonesa", 2.0))
                        .conAdicional(new Adicional("Tomate", 3.0));
            case VEGETARIANO:
                return new SandwichBuilder()
                        .conPan(new Pan("Integral", 12.0))
                        .conPrincipal(new Principal("Queso", 20.0))
                        .conAderezo(new Aderezo("Pesto", 3.5))
                        .conAdicional(new Adicional("Lechuga", 2.0))
                        .conAdicional(new Adicional("Tomate", 3.0));
            case VEGANO:
                return new SandwichBuilder()
                        .conPan(new Pan("Centeno", 11.0))
                        .conPrincipal(new Principal("Tofu", 18.0))
                        .conAderezo(new Aderezo("Hummus", 3.0))
                        .conAdicional(new Adicional("Aguacate", 4.0));
            case SIN_TACC:
                return new SandwichBuilder()
                        .conPan(new Pan("Sin TACC", 13.0))
                        .conPrincipal(new Principal("Pechuga", 22.0))
                        .conAderezo(new Aderezo("Mostaza", 1.5));
            default:
                return new SandwichBuilder();
        }
    }
}

