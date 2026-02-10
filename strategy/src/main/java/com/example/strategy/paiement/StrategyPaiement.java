package com.example.strategy.paiement;

/**
 * Interface Strategy pour les différentes méthodes de paiement.
 *
 * Cette interface définit le contrat que toutes les stratégies
 * de paiement doivent respecter.
 */
public interface StrategyPaiement {

    /**
     * Effectue le paiement du montant spécifié.
     *
     * @param montant le montant à payer
     * @return true si le paiement est réussi, false sinon
     */
    boolean payer(double montant);

    /**
     * Retourne le nom de la méthode de paiement.
     *
     * @return le nom de la stratégie de paiement
     */
    String getNomMethode();
}
