package com.example.observer.newsletter;

/**
 * Interface Observer pour le système de newsletter.
 * Définit le contrat pour tous les abonnés.
 */
public interface Abonne {

    /**
     * Reçoit une notification de nouvelle publication.
     *
     * @param article l'article publié
     */
    void recevoirNotification(Article article);

    /**
     * Retourne l'email de l'abonné.
     *
     * @return l'adresse email
     */
    String getEmail();

    /**
     * Retourne le nom de l'abonné.
     *
     * @return le nom
     */
    String getNom();
}
