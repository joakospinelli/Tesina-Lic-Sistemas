package src;

public final class SandwichBuilder {
    private SandwichBuilder() {}

    public static Sandwich clasico() {
        return new Sandwich("Clásico")
                .add(new Ingredient("Pan brioche", 100))
                .add(new Ingredient("Aderezo mayonesa", 20))
                .add(new Ingredient("Principal carne de ternera", 300))
                .add(new Ingredient("Adicional tomate", 80));
    }

    public static Sandwich vegetariano() {
        return new Sandwich("Vegetariano")
                .add(new Ingredient("Pan con semillas", 120))
                .add(new Ingredient("Sin aderezo", 0))
                .add(new Ingredient("Principal provoleta grillada", 200))
                .add(new Ingredient("Adicional berenjenas al escabeche", 100));
    }

    public static Sandwich vegano() {
        return new Sandwich("Vegano")
                .add(new Ingredient("Pan integral", 100))
                .add(new Ingredient("Aderezo salsa criolla", 20))
                .add(new Ingredient("Principal milanesa de girgolas", 500))
                .add(new Ingredient("Sin adicional", 0));
    }

    public static Sandwich sinTACC() {
        return new Sandwich("Sin TACC")
                .add(new Ingredient("Pan de chipá", 150))
                .add(new Ingredient("Aderezo salsa tártara", 18))
                .add(new Ingredient("Principal carne de pollo", 250))
                .add(new Ingredient("Adicional verduras grilladas", 200));
    }
}
