package com.example.factory;

import com.example.factory.forme.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le Simple Factory de formes.
 */
class FormeFactoryTest {

    @Test
    void testCreerCercle() {
        Forme cercle = FormeFactory.creerForme("cercle", 5.0);

        assertNotNull(cercle);
        assertTrue(cercle instanceof Cercle);
        assertEquals("Dessin d'un cercle de rayon 5.0", cercle.dessiner());
        assertEquals(Math.PI * 25, cercle.calculerSurface(), 0.001);
    }

    @Test
    void testCreerRectangle() {
        Forme rectangle = FormeFactory.creerForme("rectangle", 4.0, 3.0);

        assertNotNull(rectangle);
        assertTrue(rectangle instanceof Rectangle);
        assertEquals("Dessin d'un rectangle de 4.0x3.0", rectangle.dessiner());
        assertEquals(12.0, rectangle.calculerSurface());
    }

    @Test
    void testCreerTriangle() {
        Forme triangle = FormeFactory.creerForme("triangle", 6.0, 4.0);

        assertNotNull(triangle);
        assertTrue(triangle instanceof Triangle);
        assertEquals("Dessin d'un triangle de base 6.0 et hauteur 4.0", triangle.dessiner());
        assertEquals(12.0, triangle.calculerSurface());
    }

    @Test
    void testTypeInconnu() {
        assertThrows(IllegalArgumentException.class, () -> {
            FormeFactory.creerForme("hexagone", 5.0);
        });
    }

    @Test
    void testCaseInsensitive() {
        Forme cercle = FormeFactory.creerForme("CERCLE", 3.0);
        assertNotNull(cercle);
        assertTrue(cercle instanceof Cercle);
    }
}
