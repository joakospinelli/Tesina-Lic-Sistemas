import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class Test {

    Director director = new Director(new SandwichBuilder());

    Sandwich clasico = new SandwichBuilder()
    .conPan(new Brioche())
    .conAderezo(new Mayonesa())
    .conPrincipal(new Ternera())
    .conAdicional((new Tomate()));

Sandwich vegetariano = new SandwichBuilder()
    .conPan(new ConSemillas())
    .conPrincipal(new Provoleta())
    .conAdicional((new Berenjenas()));

Sandwich vegano = new SandwichBuilder()
    .conPan(new Integral())
    .conAderezo(new SalsaCriolla())
    .conPrincipal(new MilanesaDeGirgolas());

Sandwich sinTACC = new SandwichBuilder()
    .conPan(new Chipa())
    .conAderezo(new SalsaTartara())
    .conPrincipal(new Pollo())
    .conAdicional((new VerdurasGrilladas()));
    
    @Test
    public void testClasico() {
        assertEquals(clasico.getPrecio(), 100 + 20 + 300 + 80);
    }

    @Test
    public void testVegetariano() {
        assertEquals(vegetariano.getPrecio(), 120 + 200 + 100);
    }

    @Test
    public void testVegano() {
        assertEquals(vegano.getPrecio(), 100 + 20 + 500);
    }

    @Test
    public void testSinTACC() {
        assertEquals(sinTACC.getPrecio(), 150 + 18 + 250 + 200);
    }

    @Test
    public void testDirector() {
        Sandwich s1 = director.construirSandwich(SandwichType.CLASICO);
        Sandwich s2 = director.construirSandwich(SandwichType.VEGETARIANO);
        assertEquals(s1.getPrecio(), clasico.getPrecio());
        assertEquals(s2.getPrecio(), vegetariano.getPrecio());
    }
}