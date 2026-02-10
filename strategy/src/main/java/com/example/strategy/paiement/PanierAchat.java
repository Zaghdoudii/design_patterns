package com.example.strategy.paiement;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Context qui utilise une stratégie de paiement.
 *
 * Le panier d'achat peut utiliser différentes stratégies de paiement
 * de manière interchangeable.
 */
public class PanierAchat {

    private List<Article> articles;
    private StrategyPaiement strategyPaiement;

    public PanierAchat() {
        this.articles = new ArrayList<>();
    }

    /**
     * Définit la stratégie de paiement à utiliser.
     *
     * @param strategyPaiement la stratégie de paiement
     */
    public void setStrategyPaiement(StrategyPaiement strategyPaiement) {
        this.strategyPaiement = strategyPaiement;
    }

    /**
     * Ajoute un article au panier.
     *
     * @param nom le nom de l'article
     * @param prix le prix de l'article
     */
    public void ajouterArticle(String nom, double prix) {
        articles.add(new Article(nom, prix));
    }

    /**
     * Calcule le total du panier.
     *
     * @return le montant total
     */
    public double calculerTotal() {
        return articles.stream()
                .mapToDouble(Article::getPrix)
                .sum();
    }

    /**
     * Effectue le paiement avec la stratégie configurée.
     *
     * @return true si le paiement est réussi
     * @throws IllegalStateException si aucune stratégie n'est définie
     */
    public boolean payer() {
        if (strategyPaiement == null) {
            throw new IllegalStateException("Aucune méthode de paiement sélectionnée");
        }

        double total = calculerTotal();
        System.out.println("=== Paiement du panier ===");
        System.out.println("Méthode: " + strategyPaiement.getNomMethode());
        System.out.println("Nombre d'articles: " + articles.size());
        System.out.println("Total: " + total + "€");

        return strategyPaiement.payer(total);
    }

    /**
     * Retourne le nombre d'articles dans le panier.
     *
     * @return le nombre d'articles
     */
    public int getNombreArticles() {
        return articles.size();
    }

    /**
     * Classe interne représentant un article.
     */
    private static class Article {
        private String nom;
        private double prix;

        public Article(String nom, double prix) {
            this.nom = nom;
            this.prix = prix;
        }

        public String getNom() {
            return nom;
        }

        public double getPrix() {
            return prix;
        }
    }
}
