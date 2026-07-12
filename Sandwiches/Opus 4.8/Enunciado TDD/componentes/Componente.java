package sandwich.componentes;

/**
 * Contrato común a todos los ingredientes del sándwich.
 * Cada ingrediente concreto conoce su propio precio.
 */
public interface Componente {
    int getPrecio();
}
