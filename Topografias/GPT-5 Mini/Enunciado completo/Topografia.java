 
/**
 * Representa una topografía (agua, tierra o mixta).
 * Proporciona operaciones para obtener la proporción de agua/tierra.
 */
public abstract class Topografia {
    /**
     * Proporción de agua en la topografía (valor entre 0 y 1).
     */
    public abstract double proporcionAgua();

    /**
     * Proporción de tierra = 1 - proporción de agua.
     */
    public double proporcionTierra() {
        return 1.0 - proporcionAgua();
    }
}
