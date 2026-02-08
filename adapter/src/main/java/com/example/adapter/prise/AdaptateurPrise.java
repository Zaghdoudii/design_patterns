package com.example.adapter.prise;

/**
 * Adaptateur qui permet d'utiliser une prise américaine
 * comme si c'était une prise européenne.
 *
 * L'adaptateur convertit le 110V en 220V.
 */
public class AdaptateurPrise implements PriseEuropeenne {

    private final PriseAmericaine priseAmericaine;

    public AdaptateurPrise(PriseAmericaine priseAmericaine) {
        this.priseAmericaine = priseAmericaine;
    }

    @Override
    public String fournirCourant220V() {
        // Récupère le courant 110V et le "convertit" en 220V
        String courant110V = priseAmericaine.fournirCourant110V();
        return "Conversion: " + courant110V + " -> Courant 220V adapté";
    }
}
