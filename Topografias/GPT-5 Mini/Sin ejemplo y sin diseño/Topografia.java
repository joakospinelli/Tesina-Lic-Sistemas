 
/**
 * Representa una topografía (agua, tierra o mixta).
 * Proporciona la operación para obtener la proporción de agua.
 */
public abstract class Topografia {
    /**
     * Retorna la proporción de agua en el rango [0,1].
     */
    public abstract double proporcionAgua();

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();
}
