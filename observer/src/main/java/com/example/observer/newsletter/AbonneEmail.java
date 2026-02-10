package com.example.observer.newsletter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

/**
 * Observateur concret représentant un abonné par email.
 * Peut s'abonner à des catégories spécifiques.
 */
public class AbonneEmail implements Abonne {

    private final String nom;
    private final String email;
    private final Set<String> categoriesAbonnees;
    private final List<Notification> notifications;

    public AbonneEmail(String nom, String email) {
        this.nom = nom;
        this.email = email;
        this.categoriesAbonnees = new HashSet<>();
        this.notifications = new ArrayList<>();
    }

    /**
     * Crée un abonné avec des catégories prédéfinies.
     */
    public AbonneEmail(String nom, String email, Set<String> categories) {
        this(nom, email);
        this.categoriesAbonnees.addAll(categories);
    }

    @Override
    public void recevoirNotification(Article article) {
        // Si aucune catégorie spécifiée, recevoir tout
        // Sinon, vérifier si la catégorie correspond
        if (categoriesAbonnees.isEmpty() ||
            categoriesAbonnees.contains(article.getCategorie().toLowerCase())) {

            Notification notification = new Notification(nom, email, article);
            notifications.add(notification);

            // Simulation d'envoi d'email
            System.out.printf("[EMAIL] Envoi à %s <%s>: Nouvel article - %s%n",
                    nom, email, article.getTitre());
        }
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getNom() {
        return nom;
    }

    /**
     * Ajoute une catégorie aux abonnements.
     *
     * @param categorie la catégorie à ajouter
     */
    public void ajouterCategorie(String categorie) {
        categoriesAbonnees.add(categorie.toLowerCase());
    }

    /**
     * Supprime une catégorie des abonnements.
     *
     * @param categorie la catégorie à supprimer
     */
    public void supprimerCategorie(String categorie) {
        categoriesAbonnees.remove(categorie.toLowerCase());
    }

    /**
     * Retourne les catégories abonnées.
     *
     * @return ensemble des catégories
     */
    public Set<String> getCategoriesAbonnees() {
        return new HashSet<>(categoriesAbonnees);
    }

    /**
     * Retourne toutes les notifications reçues.
     *
     * @return liste des notifications
     */
    public List<Notification> getNotifications() {
        return new ArrayList<>(notifications);
    }

    /**
     * Retourne le nombre de notifications.
     *
     * @return nombre de notifications
     */
    public int getNombreNotifications() {
        return notifications.size();
    }

    /**
     * Efface toutes les notifications.
     */
    public void effacerNotifications() {
        notifications.clear();
    }

    @Override
    public String toString() {
        return String.format("AbonneEmail{nom='%s', email='%s', categories=%s, notifications=%d}",
                nom, email, categoriesAbonnees, notifications.size());
    }
}
