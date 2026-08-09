/**
 * Excepcion no comprobada que se lanza cuando el grafo de dependencias contiene
 * un ciclo y, por lo tanto, no admite un orden de ejecucion valido.
 */
public class DependenciaCiclicaException extends RuntimeException {

    public DependenciaCiclicaException() {
        super("El grafo de dependencias contiene un ciclo.");
    }

    public DependenciaCiclicaException(String mensaje) {
        super(mensaje);
    }
}
