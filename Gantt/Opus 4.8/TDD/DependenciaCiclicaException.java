/**
 * Se lanza cuando el grafo de dependencias de un {@link Proyecto} contiene
 * un ciclo, ya que en ese caso no existe un orden válido de ejecución y no
 * es posible calcular la ruta crítica.
 */
public class DependenciaCiclicaException extends RuntimeException {

    public DependenciaCiclicaException(String mensaje) {
        super(mensaje);
    }
}
