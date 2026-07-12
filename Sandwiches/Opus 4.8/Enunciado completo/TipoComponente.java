package sandwiches;

/**
 * Categorías de componentes que puede tener un sándwich.
 *
 * <p>Un sándwich admite a lo sumo un componente de cada tipo. Algunos tipos son
 * opcionales (por ejemplo el vegetariano no lleva aderezo y el vegano no lleva
 * adicional), lo que se resuelve simplemente no agregándolos al construirlo.
 */
public enum TipoComponente {
    PAN("pan"),
    ADEREZO("aderezo"),
    PRINCIPAL("principal"),
    ADICIONAL("adicional");

    private final String etiqueta;

    TipoComponente(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String etiqueta() {
        return etiqueta;
    }
}
