package com.example.observer.meteo;

/**
 * Interface Observer pour le pattern Observer.
 * Définit le contrat que doivent respecter tous les observateurs.
 */
public interface Observer {

    /**
     * Méthode appelée lorsque le sujet notifie un changement.
     *
     * @param temperature la température actuelle en degrés Celsius
     * @param humidite l'humidité actuelle en pourcentage
     * @param pression la pression atmosphérique en hPa
     */
    void actualiser(float temperature, float humidite, float pression);

    /**
     * Retourne le nom de l'observateur.
     *
     * @return le nom identifiant cet observateur
     */
    String getNom();
}
