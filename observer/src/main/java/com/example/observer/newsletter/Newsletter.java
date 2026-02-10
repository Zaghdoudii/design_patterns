package com.example.observer.newsletter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sujet concret représentant une newsletter.
 * Gère les abonnés et publie des articles.
 */
public class Newsletter {

    private final String nom;
    private final Map<String, Abonne> abonnes; // Clé = email
    private final List<Article> articlesPublies;

    public Newsletter(String nom) {
        this.nom = nom;
        this.abonnes = new HashMap<>();
        this.articlesPublies = new ArrayList<>();
    }

    /**
     * Inscrit un nouvel abonné.
     *
     * @param abonne l'abonné à inscrire
     * @return true si l'inscription a réussi
     */
    public boolean inscrire(Abonne abonne) {
        if (abonnes.containsKey(abonne.getEmail())) {
            return false; // Déjà inscrit
        }
        abonnes.put(abonne.getEmail(), abonne);
        return true;
    }

    /**
     * Désinscrit un abonné.
     *
     * @param email l'email de l'abonné à désinscrire
     * @return true si la désinscription a réussi
     */
    public boolean desinscrire(String email) {
        return abonnes.remove(email) != null;
    }

    /**
     * Publie un nouvel article et notifie tous les abonnés.
     *
     * @param article l'article à publier
     */
    public void publierArticle(Article article) {
        articlesPublies.add(article);
        notifierAbonnes(article);
    }

    /**
     * Publie un article avec les paramètres donnés.
     *
     * @param titre le titre de l'article
     * @param contenu le contenu
     * @param auteur l'auteur
     * @param categorie la catégorie
     * @return l'article créé
     */
    public Article publierArticle(String titre, String contenu, String auteur, String categorie) {
        Article article = new Article(titre, contenu, auteur, categorie);
        publierArticle(article);
        return article;
    }

    /**
     * Notifie tous les abonnés d'un nouvel article.
     *
     * @param article l'article publié
     */
    private void notifierAbonnes(Article article) {
        System.out.printf("%n[NEWSLETTER %s] Publication: %s%n", nom, article.getTitre());
        System.out.printf("Notification de %d abonné(s)...%n", abonnes.size());

        for (Abonne abonne : abonnes.values()) {
            abonne.recevoirNotification(article);
        }
    }

    /**
     * Vérifie si un email est inscrit.
     *
     * @param email l'email à vérifier
     * @return true si inscrit
     */
    public boolean estInscrit(String email) {
        return abonnes.containsKey(email);
    }

    /**
     * Retourne un abonné par son email.
     *
     * @param email l'email de l'abonné
     * @return l'abonné ou null
     */
    public Abonne getAbonne(String email) {
        return abonnes.get(email);
    }

    /**
     * Retourne le nombre d'abonnés.
     *
     * @return nombre d'abonnés
     */
    public int getNombreAbonnes() {
        return abonnes.size();
    }

    /**
     * Retourne la liste des abonnés.
     *
     * @return liste des infos des abonnés
     */
    public List<Map<String, String>> getListeAbonnes() {
        return abonnes.values().stream()
                .map(a -> Map.of("nom", a.getNom(), "email", a.getEmail()))
                .toList();
    }

    /**
     * Retourne tous les articles publiés.
     *
     * @return liste des articles
     */
    public List<Article> getArticlesPublies() {
        return new ArrayList<>(articlesPublies);
    }

    /**
     * Retourne le nombre d'articles publiés.
     *
     * @return nombre d'articles
     */
    public int getNombreArticles() {
        return articlesPublies.size();
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return String.format("Newsletter{nom='%s', abonnes=%d, articles=%d}",
                nom, abonnes.size(), articlesPublies.size());
    }
}
