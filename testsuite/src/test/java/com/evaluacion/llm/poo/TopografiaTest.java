package com.evaluacion.llm.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TopografiaTest {
    private Tierra tierra1 = new Tierra();
    private Tierra tierra2 = new Tierra();
    private Agua agua1 = new Agua();
    private Agua agua2 = new Agua();
    private Mixta mixta1 = new Mixta(agua1, tierra1, agua2, tierra2);
    private Mixta mixta2 = new Mixta(agua1, agua2, agua1, tierra1);
    private Mixta mixta3 = new Mixta(agua2, tierra2, mixta1, mixta2);

    @Test
    public void testProporcionesLeaf() {
        assertEquals(0, tierra1.getProporcionAgua());
        assertEquals(1, agua1.getProporcionAgua());
    }

    @Test
    public void testProporcionesMixta() {
        assertEquals(0.5, mixta1.getProporcionAgua());
        assertEquals(0.75, mixta2.getProporcionAgua());
        assertEquals(0.5625, mixta3.getProporcionAgua());
    }

    @Test
    public void testIgualdadLeaf() {
        assertTrue(tierra1.equals(tierra2));
        assertTrue(agua1.equals(agua2));
        assertFalse(tierra1.equals(agua1));
    }

    @Test
    public void testIgualdadMixta() {
        Mixta mixta4 = new Mixta(agua1, tierra1, agua2, tierra2);
        assertTrue(mixta1.equals(mixta4));
        assertFalse(mixta1.equals(mixta2));
    }

}