import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class Test {

    Director director = new Director(new SandwichBuilder());

    Sandwich clasico = new SandwichBuilder()
    .conPan(new Pan("Brioche", 100))
    .conAderezo(new Aderezo("Mayonesa", 20))
    .conPrincipal(new Principal("Ternera", 300))
    .conAdicional((new Adicional("Tomate", 80)));

Sandwich vegetariano = new SandwichBuilder()
    .conPan(new Pan("Con semillas", 120))
    .conPrincipal(new Principal("Provoleta", 200))
    .conAdicional((new Adicional("Berenjenas", 100)));

Sandwich vegano = new SandwichBuilder()
    .conPan(new Pan("Integral", 100))
    .conAderezo(new Aderezo("Salsa criolla", 20))
    .conPrincipal(new Principal("Milanesa de girgolas", 500));

Sandwich sinTACC = new SandwichBuilder()
    .conPan(new Pan("Chipa", 150))
    .conAderezo(new Aderezo("Salsa tártara", 18))
    .conPrincipal(new Principal("Pollo", 250))
    .conAdicional(new Adicional("Verduras grilladas", 200));
    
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