package com.example.strategy.paiement;

/**
 * Stratégie concrète pour le paiement en cryptomonnaie.
 */
public class PaiementCryptomonnaie implements StrategyPaiement {

    private String adresseWallet;
    private String typeCrypto;

    public PaiementCryptomonnaie(String adresseWallet, String typeCrypto) {
        this.adresseWallet = adresseWallet;
        this.typeCrypto = typeCrypto;
    }

    @Override
    public boolean payer(double montant) {
        // Simulation de la validation du wallet
        if (adresseWallet == null || adresseWallet.length() < 26) {
            System.out.println("Adresse wallet invalide");
            return false;
        }

        // Conversion simulée en crypto (taux fictif)
        double tauxConversion = typeCrypto.equalsIgnoreCase("BTC") ? 0.000025 : 0.00042;
        double montantCrypto = montant * tauxConversion;

        System.out.println("Paiement de " + montant + "€ (" + montantCrypto + " " + typeCrypto + ") effectué depuis le wallet " + adresseWallet.substring(0, 8) + "...");
        return true;
    }

    @Override
    public String getNomMethode() {
        return "Cryptomonnaie (" + typeCrypto + ")";
    }
}
