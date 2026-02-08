package com.example.adapter.prise;

/**
 * Interface pour les prises européennes (220V).
 * C'est l'interface cible que le client utilise.
 */
public interface PriseEuropeenne {

    /**
     * Fournit du courant en 220V.
     * @return description du courant fourni
     */
    String fournirCourant220V();
}
