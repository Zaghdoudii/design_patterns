package com.example.factory;

import com.example.factory.vehicule.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le Factory Method de véhicules.
 */
class VehiculeFactoryTest {

    @Test
    void testVoitureFactory() {
        VehiculeFactory factory = new VoitureFactory();
        Vehicule vehicule = factory.creerVehicule();

        assertNotNull(vehicule);
        assertTrue(vehicule instanceof Voiture);
        assertEquals(4, vehicule.getNombreRoues());
        assertTrue(vehicule.demarrer().contains("voiture"));
    }

    @Test
    void testMotoFactory() {
        VehiculeFactory factory = new MotoFactory();
        Vehicule vehicule = factory.creerVehicule();

        assertNotNull(vehicule);
        assertTrue(vehicule instanceof Moto);
        assertEquals(2, vehicule.getNombreRoues());
        assertTrue(vehicule.demarrer().contains("moto"));
    }

    @Test
    void testVeloFactory() {
        VehiculeFactory factory = new VeloFactory();
        Vehicule vehicule = factory.creerVehicule();

        assertNotNull(vehicule);
        assertTrue(vehicule instanceof Velo);
        assertEquals(2, vehicule.getNombreRoues());
        assertTrue(vehicule.demarrer().contains("vélo"));
    }

    @Test
    void testPreparerVehicule() {
        VehiculeFactory voitureFactory = new VoitureFactory();
        String resultat = voitureFactory.preparerVehicule();

        assertTrue(resultat.contains("voiture"));
        assertTrue(resultat.contains("Roues: 4"));
    }

    @Test
    void testPolymorphisme() {
        VehiculeFactory[] factories = {
            new VoitureFactory(),
            new MotoFactory(),
            new VeloFactory()
        };

        for (VehiculeFactory factory : factories) {
            Vehicule vehicule = factory.creerVehicule();
            assertNotNull(vehicule);
            assertTrue(vehicule.getNombreRoues() > 0);
            assertNotNull(vehicule.demarrer());
        }
    }
}
