package sandwiches;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Constructor fluido de sándwiches (patrón Builder).
 *
 * <p>Resuelve la dificultad de representar y crear cada variante: se agregan
 * sólo los componentes que corresponden y los opcionales simplemente se omiten.
 * Al no requerir modificar clases existentes para dar de alta un sándwich nuevo,
 * el diseño queda abierto a extensión (principio Open/Closed).
 *
 * <pre>{@code
 * Sandwich clasico = Sandwich.llamado("Clásico")
 *         .conPan("pan brioche", 100)
 *         .conAderezo("mayonesa", 20)
 *         .conPrincipal("carne de ternera", 300)
 *         .conAdicional("tomate", 80)
 *         .build();
 * }</pre>
 */
public final class SandwichBuilder {

    private final String nombre;
    private final Map<TipoComponente, Componente> componentes = new EnumMap<>(TipoComponente.class);

    SandwichBuilder(String nombre) {
        this.nombre = Objects.requireNonNull(nombre, "El sándwich necesita un nombre");
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del sándwich no puede estar vacío");
        }
    }

    public SandwichBuilder conPan(String nombre, int precio) {
        return con(new Componente(TipoComponente.PAN, nombre, precio));
    }

    public SandwichBuilder conAderezo(String nombre, int precio) {
        return con(new Componente(TipoComponente.ADEREZO, nombre, precio));
    }

    public SandwichBuilder conPrincipal(String nombre, int precio) {
        return con(new Componente(TipoComponente.PRINCIPAL, nombre, precio));
    }

    public SandwichBuilder conAdicional(String nombre, int precio) {
        return con(new Componente(TipoComponente.ADICIONAL, nombre, precio));
    }

    /** Agrega un componente cualquiera; útil para tipos futuros o casos genéricos. */
    public SandwichBuilder con(Componente componente) {
        Objects.requireNonNull(componente, "El componente no puede ser nulo");
        if (componentes.containsKey(componente.tipo())) {
            throw new IllegalStateException(
                    "El sándwich ya tiene un componente de tipo " + componente.tipo().etiqueta());
        }
        componentes.put(componente.tipo(), componente);
        return this;
    }

    public Sandwich build() {
        if (!componentes.containsKey(TipoComponente.PAN)) {
            throw new IllegalStateException("Un sándwich debe tener pan");
        }
        if (!componentes.containsKey(TipoComponente.PRINCIPAL)) {
            throw new IllegalStateException("Un sándwich debe tener un principal");
        }
        return new Sandwich(nombre, componentes);
    }
}
