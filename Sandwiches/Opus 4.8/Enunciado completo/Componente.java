package sandwiches;

import java.util.Objects;

/**
 * Componente individual de un sándwich (por ejemplo "pan brioche" a 100 pesos).
 *
 * <p>Es un objeto de valor inmutable: conoce su tipo, su nombre y su precio en
 * pesos. El precio se expresa como un entero de pesos porque el enunciado sólo
 * maneja montos enteros.
 */
public record Componente(TipoComponente tipo, String nombre, int precio) {

    public Componente {
        Objects.requireNonNull(tipo, "El tipo del componente es obligatorio");
        Objects.requireNonNull(nombre, "El nombre del componente es obligatorio");
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del componente no puede estar vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + precio);
        }
    }
}
