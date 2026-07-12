public class Director {

    public Sandwich construirSandwich(SandwichType tipo) {
        SandwichBuilder b = new SandwichBuilder();
        switch (tipo) {
            case CLASICO:
                return b
                    .conPan(new Brioche())
                    .conAderezo(new Mayonesa())
                    .conPrincipal(new Ternera())
                    .conAdicional(new Tomate())
                    .build();
            case VEGETARIANO:
                return b
                    .conPan(new PanIntegral())
                    .conAderezo(new Mostaza())
                    .conPrincipal(new Queso())
                    .conAdicional(new Tomate())
                    .build();
            case VEGANO:
                return b
                    .conPan(new PanIntegral())
                    .conAderezo(new MayonesaVegana())
                    .conPrincipal(new HamburguesaVegana())
                    .conAdicional(new Lechuga())
                    .build();
            case SIN_TACC:
                return b
                    .conPan(new PanSinTacc())
                    .conAderezo(new Mostaza())
                    .conPrincipal(new Pollo())
                    .conAdicional(new Tomate())
                    .build();
            default:
                return b.build();
        }
    }
}
