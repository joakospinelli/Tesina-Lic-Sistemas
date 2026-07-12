package sandwiches;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Un sándwich es un nombre y un conjunto de componentes (a lo sumo uno por tipo).
 *
 * <p>Su precio es, por definición del enunciado, la suma del precio de cada uno
 * de sus componentes. La clase es inmutable y se construye mediante
 * {@link SandwichBuilder}, lo que resuelve la dificultad de crear y representar
 * cada variante (los componentes opcionales simplemente no se agregan).
 */
public final class Sandwich {

    private final String nombre;
    private final Map<TipoComponente, Componente> componentes;

    Sandwich(String nombre, Map<TipoComponente, Componente> componentes) {
        this.nombre = Objects.requireNonNull(nombre, "El sándwich necesita un nombre");
        this.componentes = Collections.unmodifiableMap(new EnumMap<>(componentes));
    }

    /** Punto de entrada para construir un sándwich de forma fluida. */
    public static SandwichBuilder llamado(String nombre) {
        return new SandwichBuilder(nombre);
    }

    public String nombre() {
        return nombre;
    }

    public Collection<Componente> componentes() {
        return componentes.values();
    }

    /** Precio total = suma del precio de todos los componentes. */
    public int precio() {
        return componentes.values().stream()
                .mapToInt(Componente::precio)
                .sum();
    }

    /** Detalle legible del sándwich con el precio de cada componente y el total. */
    public String detalle() {
        String lineas = componentes.values().stream()
                .map(c -> String.format("  - %-10s %-28s $%d",
                        c.tipo().etiqueta(), c.nombre(), c.precio()))
                .collect(Collectors.joining(System.lineSeparator()));
        return String.format("%s ($%d)%n%s", nombre, precio(), lineas);
    }

    @Override
    public String toString() {
        return String.format("%s ($%d)", nombre, precio());
    }
}
