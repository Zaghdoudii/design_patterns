package com.example.adapter.prise;

/**
 * Un appareil européen qui nécessite du 220V.
 * C'est le client qui utilise l'interface PriseEuropeenne.
 */
public class AppareilEuropeen {

    private final String nom;

    public AppareilEuropeen(String nom) {
        this.nom = nom;
    }

    /**
     * Branche l'appareil sur une prise européenne.
     * @param prise la prise (peut être un adaptateur)
     * @return message de fonctionnement
     */
    public String brancher(PriseEuropeenne prise) {
        String courant = prise.fournirCourant220V();
        return nom + " fonctionne avec: " + courant;
    }
}
