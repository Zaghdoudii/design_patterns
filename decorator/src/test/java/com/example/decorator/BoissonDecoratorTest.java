package com.example.decorator;

import com.example.decorator.cafe.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le pattern Decorator.
 */
public class BoissonDecoratorTest {

    @Test
    void testEspressoSimple() {
        Boisson espresso = new Espresso();
        assertEquals("Espresso", espresso.getDescription());
        assertEquals(1.99, espresso.getPrix(), 0.01);
    }

    @Test
    void testLatteSimple() {
        Boisson latte = new Latte();
        assertEquals("Latte", latte.getDescription());
        assertEquals(2.49, latte.getPrix(), 0.01);
    }

    @Test
    void testEspressoAvecLait() {
        Boisson boisson = new LaitDecorator(new Espresso());
        assertEquals("Espresso + Lait", boisson.getDescription());
        assertEquals(2.49, boisson.getPrix(), 0.01);
    }

    @Test
    void testEspressoAvecSucre() {
        Boisson boisson = new SucreDecorator(new Espresso());
        assertEquals("Espresso + Sucre", boisson.getDescription());
        assertEquals(2.19, boisson.getPrix(), 0.01);
    }

    @Test
    void testLatteAvecChantilly() {
        Boisson boisson = new ChantillyDecorator(new Latte());
        assertEquals("Latte + Chantilly", boisson.getDescription());
        assertEquals(3.19, boisson.getPrix(), 0.01);
    }

    @Test
    void testDecoratorsMultiples() {
        Boisson boisson = new ChantillyDecorator(
                new SucreDecorator(
                        new LaitDecorator(
                                new Espresso()
                        )
                )
        );
        assertEquals("Espresso + Lait + Sucre + Chantilly", boisson.getDescription());
        assertEquals(3.39, boisson.getPrix(), 0.01);
    }
}
