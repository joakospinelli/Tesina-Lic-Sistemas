package topografia;

/**
 * Topografía formada únicamente por tierra.
 *
 * <p>Al ser un {@code record} sin componentes, todas las instancias de {@code Tierra}
 * son iguales entre sí y distintas de {@link Agua} y de {@link TopografiaMixta}.
 */
public record Tierra() implements Topografia {

    @Override
    public double proporcionDeAgua() {
        return 0.0;
    }
}
