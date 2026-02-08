package com.example.factory.vehicule;

/**
 * Interface représentant un véhicule.
 */
public interface Vehicule {

    /**
     * Démarre le véhicule.
     * @return message de démarrage
     */
    String demarrer();

    /**
     * Retourne le nombre de roues.
     * @return nombre de roues
     */
    int getNombreRoues();
}
