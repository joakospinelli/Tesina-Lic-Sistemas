public final class Tierra implements Topografia {
    private static final Tierra INSTANCE = new Tierra();
    private Tierra() {}
    public static Tierra of() {
        return INSTANCE;
    }
    @Override
    public double proporcionAgua() {
        return 0.0;
    }
    @Override
    public String toString() {
        return "Tierra";
    }
}