package com.example.observer.meteo;

/**
 * Observateur concret affichant les conditions actuelles.
 * Affiche la température et l'humidité courantes.
 */
public class AffichageConditions implements Observer {

    private final String nom;
    private float temperature;
    private float humidite;
    private String dernierAffichage;

    public AffichageConditions(String nom) {
        this.nom = nom;
        this.dernierAffichage = "";
    }

    public AffichageConditions() {
        this("Affichage Conditions");
    }

    @Override
    public void actualiser(float temperature, float humidite, float pression) {
        this.temperature = temperature;
        this.humidite = humidite;
        this.dernierAffichage = afficher();
    }

    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Génère l'affichage des conditions actuelles.
     *
     * @return chaîne formatée des conditions
     */
    public String afficher() {
        return String.format("=== %s ===\nTempérature: %.1f°C\nHumidité: %.1f%%",
                nom, temperature, humidite);
    }

    public String getDernierAffichage() {
        return dernierAffichage;
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidite() {
        return humidite;
    }
}
