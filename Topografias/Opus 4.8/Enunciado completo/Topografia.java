package com.evaluacion.llm.poo;

/**
 * Representa la distribución de agua y tierra de una región cuadrada del planeta.
 *
 * <p>Se modela con el patrón Composite: una topografía puede ser un caso base
 * ({@link Agua} o {@link Tierra}) o una composición de 4 sub-topografías
 * ({@link TopografiaMixta}).</p>
 *
 * <p>La proporción de agua siempre es un valor entre 0 y 1, y la proporción de
 * tierra es su complemento.</p>
 */
public abstract class Topografia {

    /**
     * Proporción de agua de esta topografía. Siempre entre 0 y 1.
     *
     * @return un valor en el intervalo [0, 1].
     */
    public abstract double proporcionDeAgua();

    /**
     * Proporción de tierra de esta topografía, definida como el complemento de
     * la proporción de agua.
     *
     * @return un valor en el intervalo [0, 1].
     */
    public double proporcionDeTierra() {
        return 1.0 - proporcionDeAgua();
    }

    /**
     * Dos topografías son iguales si tienen exactamente la misma composición:
     * mismo tipo y, en el caso de las mixtas, misma disposición de sus partes.
     */
    @Override
    public abstract boolean equals(Object otra);

    @Override
    public abstract int hashCode();
}
