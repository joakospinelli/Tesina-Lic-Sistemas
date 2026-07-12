package sandwich;

import sandwich.componentes.adicional.Berenjenas;
import sandwich.componentes.adicional.Tomate;
import sandwich.componentes.adicional.VerdurasGrilladas;
import sandwich.componentes.aderezo.Mayonesa;
import sandwich.componentes.aderezo.SalsaCriolla;
import sandwich.componentes.aderezo.SalsaTartara;
import sandwich.componentes.pan.Brioche;
import sandwich.componentes.pan.Chipa;
import sandwich.componentes.pan.ConSemillas;
import sandwich.componentes.pan.Integral;
import sandwich.componentes.principal.MilanesaDeGirgolas;
import sandwich.componentes.principal.Pollo;
import sandwich.componentes.principal.Provoleta;
import sandwich.componentes.principal.Ternera;

/**
 * Encapsula las "recetas" predefinidas más comunes (variante del patrón
 * Builder). Reutiliza un único {@link SandwichBuilder} y centraliza las
 * secuencias de construcción para no repetir la configuración en cada uso.
 */
public class Director {

    private final SandwichBuilder builder;

    public Director(SandwichBuilder builder) {
        this.builder = builder;
    }

    /** Arma la receta indicada y devuelve un producto inmutable e independiente. */
    public Sandwich construirSandwich(SandwichType tipo) {
        return switch (tipo) {
            case CLASICO -> builder.reset()
                    .conPan(new Brioche())
                    .conAderezo(new Mayonesa())
                    .conPrincipal(new Ternera())
                    .conAdicional(new Tomate())
                    .build();
            case VEGETARIANO -> builder.reset()
                    .conPan(new ConSemillas())
                    .conPrincipal(new Provoleta())
                    .conAdicional(new Berenjenas())
                    .build();
            case VEGANO -> builder.reset()
                    .conPan(new Integral())
                    .conAderezo(new SalsaCriolla())
                    .conPrincipal(new MilanesaDeGirgolas())
                    .build();
            case SIN_TACC -> builder.reset()
                    .conPan(new Chipa())
                    .conAderezo(new SalsaTartara())
                    .conPrincipal(new Pollo())
                    .conAdicional(new VerdurasGrilladas())
                    .build();
        };
    }
}
