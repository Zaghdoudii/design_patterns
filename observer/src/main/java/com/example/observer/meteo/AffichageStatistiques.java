package com.example.observer.meteo;

/**
 * Observateur concret affichant les statistiques de température.
 * Calcule et affiche min, max et moyenne des températures.
 */
public class AffichageStatistiques implements Observer {

    private final String nom;
    private float temperatureMin;
    private float temperatureMax;
    private float sommeTemperatures;
    private int nombreMesures;
    private String dernierAffichage;

    public AffichageStatistiques(String nom) {
        this.nom = nom;
        this.temperatureMin = Float.MAX_VALUE;
        this.temperatureMax = Float.MIN_VALUE;
        this.sommeTemperatures = 0;
        this.nombreMesures = 0;
        this.dernierAffichage = "";
    }

    public AffichageStatistiques() {
        this("Affichage Statistiques");
    }

    @Override
    public void actualiser(float temperature, float humidite, float pression) {
        sommeTemperatures += temperature;
        nombreMesures++;

        if (temperature < temperatureMin) {
            temperatureMin = temperature;
        }
        if (temperature > temperatureMax) {
            temperatureMax = temperature;
        }

        this.dernierAffichage = afficher();
    }

    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Génère l'affichage des statistiques.
     *
     * @return chaîne formatée des statistiques
     */
    public String afficher() {
        float moyenne = nombreMesures > 0 ? sommeTemperatures / nombreMesures : 0;
        return String.format("=== %s ===\nMoyenne: %.1f°C\nMin: %.1f°C\nMax: %.1f°C\nMesures: %d",
                nom, moyenne,
                temperatureMin == Float.MAX_VALUE ? 0 : temperatureMin,
                temperatureMax == Float.MIN_VALUE ? 0 : temperatureMax,
                nombreMesures);
    }

    /**
     * Réinitialise les statistiques.
     */
    public void reinitialiser() {
        temperatureMin = Float.MAX_VALUE;
        temperatureMax = Float.MIN_VALUE;
        sommeTemperatures = 0;
        nombreMesures = 0;
        dernierAffichage = "";
    }

    public String getDernierAffichage() {
        return dernierAffichage;
    }

    public float getTemperatureMin() {
        return temperatureMin == Float.MAX_VALUE ? 0 : temperatureMin;
    }

    public float getTemperatureMax() {
        return temperatureMax == Float.MIN_VALUE ? 0 : temperatureMax;
    }

    public float getMoyenne() {
        return nombreMesures > 0 ? sommeTemperatures / nombreMesures : 0;
    }

    public int getNombreMesures() {
        return nombreMesures;
    }
}
