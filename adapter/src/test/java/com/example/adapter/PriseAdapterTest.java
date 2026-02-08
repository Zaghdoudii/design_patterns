package com.example.adapter;

import com.example.adapter.prise.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour l'adaptateur de prises électriques.
 */
class PriseAdapterTest {

    @Test
    void testPriseAmericaineDirecte() {
        PriseAmericaine prise = new PriseAmericaine();
        String resultat = prise.fournirCourant110V();

        assertTrue(resultat.contains("110V"));
        assertTrue(resultat.contains("américaine"));
    }

    @Test
    void testAdaptateurConvertit110Ven220V() {
        PriseAmericaine priseUS = new PriseAmericaine();
        PriseEuropeenne adaptateur = new AdaptateurPrise(priseUS);

        String resultat = adaptateur.fournirCourant220V();

        assertTrue(resultat.contains("220V"));
        assertTrue(resultat.contains("Conversion"));
    }

    @Test
    void testAppareilAvecAdaptateur() {
        PriseAmericaine priseUS = new PriseAmericaine();
        PriseEuropeenne adaptateur = new AdaptateurPrise(priseUS);
        AppareilEuropeen appareil = new AppareilEuropeen("Sèche-cheveux");

        String resultat = appareil.brancher(adaptateur);

        assertTrue(resultat.contains("Sèche-cheveux"));
        assertTrue(resultat.contains("220V"));
    }

    @Test
    void testDifferentsAppareils() {
        PriseAmericaine priseUS = new PriseAmericaine();
        PriseEuropeenne adaptateur = new AdaptateurPrise(priseUS);

        AppareilEuropeen laptop = new AppareilEuropeen("Laptop");
        AppareilEuropeen telephone = new AppareilEuropeen("Téléphone");

        assertTrue(laptop.brancher(adaptateur).contains("Laptop"));
        assertTrue(telephone.brancher(adaptateur).contains("Téléphone"));
    }
}
