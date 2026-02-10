package com.example.observer.meteo;

/**
 * Observateur concret affichant les prévisions météo.
 * Base les prévisions sur les changements de pression atmosphérique.
 */
public class AffichagePrevisions implements Observer {

    private final String nom;
    private float pressionActuelle;
    private float pressionPrecedente;
    private String prevision;
    private String dernierAffichage;

    public AffichagePrevisions(String nom) {
        this.nom = nom;
        this.pressionActuelle = 1013.25f; // Pression standard au niveau de la mer
        this.pressionPrecedente = 1013.25f;
        this.prevision = "Stable";
        this.dernierAffichage = "";
    }

    public AffichagePrevisions() {
        this("Affichage Prévisions");
    }

    @Override
    public void actualiser(float temperature, float humidite, float pression) {
        pressionPrecedente = pressionActuelle;
        pressionActuelle = pression;
        calculerPrevision();
        this.dernierAffichage = afficher();
    }

    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Calcule la prévision basée sur le changement de pression.
     */
    private void calculerPrevision() {
        float difference = pressionActuelle - pressionPrecedente;

        if (difference > 2) {
            prevision = "Amélioration - Temps ensoleillé en vue!";
        } else if (difference > 0.5) {
            prevision = "Légère amélioration - Éclaircies possibles";
        } else if (difference < -2) {
            prevision = "Dégradation - Pluie ou orage probable";
        } else if (difference < -0.5) {
            prevision = "Légère dégradation - Nuages en approche";
        } else {
            prevision = "Stable - Conditions inchangées";
        }
    }

    /**
     * Génère l'affichage des prévisions.
     *
     * @return chaîne formatée des prévisions
     */
    public String afficher() {
        return String.format("=== %s ===\nPression: %.1f hPa\nTendance: %s\nPrévision: %s",
                nom, pressionActuelle,
                getTendance(),
                prevision);
    }

    /**
     * Retourne la tendance de pression.
     */
    private String getTendance() {
        float diff = pressionActuelle - pressionPrecedente;
        if (diff > 0.5) return "↑ En hausse";
        if (diff < -0.5) return "↓ En baisse";
        return "→ Stable";
    }

    public String getDernierAffichage() {
        return dernierAffichage;
    }

    public String getPrevision() {
        return prevision;
    }

    public float getPressionActuelle() {
        return pressionActuelle;
    }
}
