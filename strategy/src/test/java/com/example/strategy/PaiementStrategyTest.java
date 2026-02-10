package com.example.strategy;

import com.example.strategy.paiement.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour l'exemple des stratégies de paiement.
 */
class PaiementStrategyTest {

    private PanierAchat panier;

    @BeforeEach
    void setUp() {
        panier = new PanierAchat();
        panier.ajouterArticle("Livre Java", 45.99);
        panier.ajouterArticle("Clavier mécanique", 129.99);
        panier.ajouterArticle("Souris gaming", 79.99);
    }

    @Test
    void testPaiementCarteBancaire() {
        // Arrange
        StrategyPaiement strategie = new PaiementCarteBancaire(
                "1234567890123456", "12/25", "123"
        );
        panier.setStrategyPaiement(strategie);

        // Act
        boolean resultat = panier.payer();

        // Assert
        assertTrue(resultat);
        assertEquals("Carte Bancaire", strategie.getNomMethode());
    }

    @Test
    void testPaiementPayPal() {
        // Arrange
        StrategyPaiement strategie = new PaiementPayPal(
                "utilisateur@email.com", "motdepasse123"
        );
        panier.setStrategyPaiement(strategie);

        // Act
        boolean resultat = panier.payer();

        // Assert
        assertTrue(resultat);
        assertEquals("PayPal", strategie.getNomMethode());
    }

    @Test
    void testPaiementCryptomonnaie() {
        // Arrange
        StrategyPaiement strategie = new PaiementCryptomonnaie(
                "0x742d35Cc6634C0532925a3b844Bc9e7595f",
                "ETH"
        );
        panier.setStrategyPaiement(strategie);

        // Act
        boolean resultat = panier.payer();

        // Assert
        assertTrue(resultat);
        assertTrue(strategie.getNomMethode().contains("ETH"));
    }

    @Test
    void testPaiementSansStrategie() {
        // Act & Assert
        assertThrows(IllegalStateException.class, () -> panier.payer());
    }

    @Test
    void testChangementStrategieEnCoursDExecution() {
        // Arrange
        StrategyPaiement carteInvalide = new PaiementCarteBancaire(
                "123", "12/25", "123" // Numéro trop court
        );
        panier.setStrategyPaiement(carteInvalide);

        // Act - Premier essai échoue
        boolean premierEssai = panier.payer();
        assertFalse(premierEssai);

        // Changement de stratégie
        StrategyPaiement paypal = new PaiementPayPal(
                "utilisateur@email.com", "motdepasse123"
        );
        panier.setStrategyPaiement(paypal);

        // Act - Deuxième essai réussit
        boolean deuxiemeEssai = panier.payer();
        assertTrue(deuxiemeEssai);
    }

    @Test
    void testPolymorphisme() {
        // Arrange
        StrategyPaiement[] strategies = {
                new PaiementCarteBancaire("1234567890123456", "12/25", "123"),
                new PaiementPayPal("test@email.com", "password123"),
                new PaiementCryptomonnaie("0x742d35Cc6634C0532925a3b844Bc9e7595f", "BTC")
        };

        // Act & Assert
        for (StrategyPaiement strategie : strategies) {
            panier.setStrategyPaiement(strategie);
            assertNotNull(strategie.getNomMethode());
            // Toutes les stratégies doivent pouvoir être utilisées
            assertDoesNotThrow(() -> panier.payer());
        }
    }
}
