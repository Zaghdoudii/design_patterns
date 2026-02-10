package com.example.observer;

import com.example.observer.meteo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour le pattern Observer avec la station météo.
 */
class MeteoObserverTest {

    private StationMeteo stationMeteo;
    private AffichageConditions affichageConditions;
    private AffichageStatistiques affichageStatistiques;
    private AffichagePrevisions affichagePrevisions;

    @BeforeEach
    void setUp() {
        stationMeteo = new StationMeteo();
        affichageConditions = new AffichageConditions("Test Conditions");
        affichageStatistiques = new AffichageStatistiques("Test Stats");
        affichagePrevisions = new AffichagePrevisions("Test Prévisions");
    }

    @Test
    @DisplayName("Enregistrer un observateur augmente le nombre d'observateurs")
    void enregistrerObservateur_AugmenteNombre() {
        assertEquals(0, stationMeteo.getNombreObservateurs());

        stationMeteo.enregistrerObservateur(affichageConditions);

        assertEquals(1, stationMeteo.getNombreObservateurs());
    }

    @Test
    @DisplayName("Supprimer un observateur diminue le nombre d'observateurs")
    void supprimerObservateur_DiminueNombre() {
        stationMeteo.enregistrerObservateur(affichageConditions);
        stationMeteo.enregistrerObservateur(affichageStatistiques);
        assertEquals(2, stationMeteo.getNombreObservateurs());

        stationMeteo.supprimerObservateur(affichageConditions);

        assertEquals(1, stationMeteo.getNombreObservateurs());
    }

    @Test
    @DisplayName("Les observateurs sont notifiés lors de la mise à jour des mesures")
    void setMesures_NotifieTousLesObservateurs() {
        stationMeteo.enregistrerObservateur(affichageConditions);
        stationMeteo.enregistrerObservateur(affichageStatistiques);

        stationMeteo.setMesures(25.0f, 65.0f, 1013.0f);

        assertEquals(25.0f, affichageConditions.getTemperature());
        assertEquals(65.0f, affichageConditions.getHumidite());
        assertEquals(1, affichageStatistiques.getNombreMesures());
    }

    @Test
    @DisplayName("AffichageConditions affiche correctement les données")
    void affichageConditions_AfficheCorrectement() {
        stationMeteo.enregistrerObservateur(affichageConditions);

        stationMeteo.setMesures(22.5f, 70.0f, 1015.0f);

        String affichage = affichageConditions.getDernierAffichage();
        assertTrue(affichage.contains("22,5°C") || affichage.contains("22.5°C"));
        assertTrue(affichage.contains("70,0%") || affichage.contains("70.0%"));
    }

    @Test
    @DisplayName("AffichageStatistiques calcule les statistiques correctement")
    void affichageStatistiques_CalculeCorrectement() {
        stationMeteo.enregistrerObservateur(affichageStatistiques);

        stationMeteo.setMesures(20.0f, 50.0f, 1010.0f);
        stationMeteo.setMesures(25.0f, 55.0f, 1012.0f);
        stationMeteo.setMesures(22.0f, 60.0f, 1011.0f);

        assertEquals(20.0f, affichageStatistiques.getTemperatureMin());
        assertEquals(25.0f, affichageStatistiques.getTemperatureMax());
        assertEquals(22.333f, affichageStatistiques.getMoyenne(), 0.01f);
        assertEquals(3, affichageStatistiques.getNombreMesures());
    }

    @Test
    @DisplayName("AffichageStatistiques se réinitialise correctement")
    void affichageStatistiques_Reinitialise() {
        stationMeteo.enregistrerObservateur(affichageStatistiques);
        stationMeteo.setMesures(25.0f, 50.0f, 1010.0f);

        affichageStatistiques.reinitialiser();

        assertEquals(0, affichageStatistiques.getNombreMesures());
        assertEquals(0, affichageStatistiques.getMoyenne());
    }

    @Test
    @DisplayName("AffichagePrevisions détecte une amélioration")
    void affichagePrevisions_DetecteAmelioration() {
        stationMeteo.enregistrerObservateur(affichagePrevisions);

        stationMeteo.setMesures(20.0f, 50.0f, 1010.0f);
        stationMeteo.setMesures(20.0f, 50.0f, 1015.0f); // Hausse de pression

        String prevision = affichagePrevisions.getPrevision();
        assertTrue(prevision.contains("Amélioration") || prevision.contains("amélioration"));
    }

    @Test
    @DisplayName("AffichagePrevisions détecte une dégradation")
    void affichagePrevisions_DetecteDegradation() {
        stationMeteo.enregistrerObservateur(affichagePrevisions);

        stationMeteo.setMesures(20.0f, 50.0f, 1015.0f);
        stationMeteo.setMesures(20.0f, 50.0f, 1010.0f); // Baisse de pression

        String prevision = affichagePrevisions.getPrevision();
        assertTrue(prevision.contains("Dégradation") || prevision.contains("dégradation"));
    }

    @Test
    @DisplayName("Un observateur non enregistré ne reçoit pas de notifications")
    void observateurNonEnregistre_PasDeNotification() {
        // affichageConditions n'est pas enregistré
        stationMeteo.setMesures(25.0f, 65.0f, 1013.0f);

        assertEquals(0.0f, affichageConditions.getTemperature());
        assertEquals("", affichageConditions.getDernierAffichage());
    }

    @Test
    @DisplayName("Enregistrer deux fois le même observateur ne crée pas de doublon")
    void enregistrerDeuxFois_PasDeDoublon() {
        stationMeteo.enregistrerObservateur(affichageConditions);
        stationMeteo.enregistrerObservateur(affichageConditions);

        assertEquals(1, stationMeteo.getNombreObservateurs());
    }

    @Test
    @DisplayName("La liste des observateurs est correcte")
    void getObservateurs_RetourneListeCorrecte() {
        stationMeteo.enregistrerObservateur(affichageConditions);
        stationMeteo.enregistrerObservateur(affichageStatistiques);

        var observateurs = stationMeteo.getObservateurs();

        assertEquals(2, observateurs.size());
        assertTrue(observateurs.contains("Test Conditions"));
        assertTrue(observateurs.contains("Test Stats"));
    }
}
