package com.example.strategy.paiement;

/**
 * Stratégie concrète pour le paiement par carte bancaire.
 */
public class PaiementCarteBancaire implements StrategyPaiement {

    private String numeroCarte;
    private String dateExpiration;
    private String cvv;

    public PaiementCarteBancaire(String numeroCarte, String dateExpiration, String cvv) {
        this.numeroCarte = numeroCarte;
        this.dateExpiration = dateExpiration;
        this.cvv = cvv;
    }

    @Override
    public boolean payer(double montant) {
        // Simulation de la validation de la carte
        if (numeroCarte == null || numeroCarte.length() != 16) {
            System.out.println("Numéro de carte invalide");
            return false;
        }

        // Simulation du paiement
        String carteMasquee = "**** **** **** " + numeroCarte.substring(12);
        System.out.println("Paiement de " + montant + "€ effectué par carte bancaire " + carteMasquee);
        return true;
    }

    @Override
    public String getNomMethode() {
        return "Carte Bancaire";
    }
}
