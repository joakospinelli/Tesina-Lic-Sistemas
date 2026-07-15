package topografia;

/**
 * Topografía formada únicamente por agua.
 *
 * <p>Al ser un {@code record} sin componentes, todas las instancias de {@code Agua}
 * son iguales entre sí y distintas de {@link Tierra} y de {@link TopografiaMixta}.
 */
public record Agua() implements Topografia {

    @Override
    public double proporcionDeAgua() {
        return 1.0;
    }
}
