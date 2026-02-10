package com.example.strategy.paiement;

/**
 * Stratégie concrète pour le paiement via PayPal.
 */
public class PaiementPayPal implements StrategyPaiement {

    private String email;
    private String motDePasse;

    public PaiementPayPal(String email, String motDePasse) {
        this.email = email;
        this.motDePasse = motDePasse;
    }

    @Override
    public boolean payer(double montant) {
        // Simulation de l'authentification PayPal
        if (email == null || !email.contains("@")) {
            System.out.println("Email PayPal invalide");
            return false;
        }

        if (motDePasse == null || motDePasse.length() < 6) {
            System.out.println("Mot de passe PayPal invalide");
            return false;
        }

        // Simulation du paiement
        System.out.println("Paiement de " + montant + "€ effectué via PayPal (" + email + ")");
        return true;
    }

    @Override
    public String getNomMethode() {
        return "PayPal";
    }
}
