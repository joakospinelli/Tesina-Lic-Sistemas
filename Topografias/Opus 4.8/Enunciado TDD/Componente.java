/**
 * Contrato común a todos los terrenos (patrón Composite).
 *
 * <p>Tanto los elementos simples ({@link Tierra}, {@link Agua}) como el
 * elemento compuesto ({@link Mixta}) implementan esta interfaz, de modo que
 * pueden tratarse de forma uniforme y combinarse recursivamente.</p>
 */
public interface Componente {

    /**
     * Devuelve la proporción de agua del terreno.
     *
     * @return un valor entre {@code 0} (terreno totalmente seco) y {@code 1}
     *         (agua pura).
     */
    double getProporcionAgua();

    /**
     * Indica si este terreno es equivalente a otro en cuanto a su composición.
     *
     * <p>La comparación se basa en la estructura del terreno, no en su
     * proporción de agua.</p>
     *
     * @param otro el terreno con el que comparar.
     * @return {@code true} si ambos terrenos tienen la misma composición.
     */
    boolean esIgualA(Componente otro);
}
