public class DependenciaCiclicaException extends RuntimeException {
    public DependenciaCiclicaException() {
        super("Dependencia cíclica detectada en el proyecto");
    }

    public DependenciaCiclicaException(String msg) {
        super(msg);
    }
}

