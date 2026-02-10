package com.example.observer.meteo;

/**
 * Interface Sujet (Subject) pour le pattern Observer.
 * Définit les méthodes pour gérer les observateurs.
 */
public interface Sujet {

    /**
     * Enregistre un nouvel observateur.
     *
     * @param observer l'observateur à ajouter
     */
    void enregistrerObservateur(Observer observer);

    /**
     * Supprime un observateur.
     *
     * @param observer l'observateur à supprimer
     */
    void supprimerObservateur(Observer observer);

    /**
     * Notifie tous les observateurs d'un changement.
     */
    void notifierObservateurs();
}
