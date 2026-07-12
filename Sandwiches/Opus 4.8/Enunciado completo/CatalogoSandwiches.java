package sandwiches;

import java.util.List;

/**
 * Catálogo de los sándwiches conocidos por la cadena (patrón Factory).
 *
 * <p>Centraliza la receta de cada variante. Incorporar un sándwich nuevo se
 * reduce a agregar un método fábrica aquí (o construirlo directamente con
 * {@link SandwichBuilder} desde el cliente), sin tocar el resto del modelo.
 */
public final class CatalogoSandwiches {

    private CatalogoSandwiches() {
    }

    public static Sandwich clasico() {
        return Sandwich.llamado("Clásico")
                .conPan("pan brioche", 100)
                .conAderezo("mayonesa", 20)
                .conPrincipal("carne de ternera", 300)
                .conAdicional("tomate", 80)
                .build();
    }

    public static Sandwich vegetariano() {
        return Sandwich.llamado("Vegetariano")
                .conPan("pan con semillas", 120)
                // sin aderezo
                .conPrincipal("provoleta grillada", 200)
                .conAdicional("berenjenas al escabeche", 100)
                .build();
    }

    public static Sandwich vegano() {
        return Sandwich.llamado("Vegano")
                .conPan("pan integral", 100)
                .conAderezo("salsa criolla", 20)
                .conPrincipal("milanesa de gírgolas", 500)
                // sin adicional
                .build();
    }

    public static Sandwich sinTacc() {
        return Sandwich.llamado("Sin TACC")
                .conPan("pan de chipá", 150)
                .conAderezo("salsa tártara", 18)
                .conPrincipal("carne de pollo", 250)
                .conAdicional("verduras grilladas", 200)
                .build();
    }

    /** Todos los sándwiches del catálogo actual. */
    public static List<Sandwich> todos() {
        return List.of(clasico(), vegetariano(), vegano(), sinTacc());
    }
}
