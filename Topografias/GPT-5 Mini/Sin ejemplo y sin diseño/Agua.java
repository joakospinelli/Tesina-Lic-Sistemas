public final class Agua implements Topografia {
    private static final Agua INSTANCE = new Agua();
    private Agua() {}
    public static Agua of() {
        return INSTANCE;
    }
    @Override
    public double proporcionAgua() {
        return 1.0;
    }
    @Override
    public String toString() {
        return "Agua";
    }
}