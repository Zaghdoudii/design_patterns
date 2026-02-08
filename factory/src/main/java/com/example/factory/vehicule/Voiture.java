package com.example.factory.vehicule;

/**
 * Implémentation d'une voiture.
 */
public class Voiture implements Vehicule {

    @Override
    public String demarrer() {
        return "La voiture démarre avec un moteur à 4 cylindres";
    }

    @Override
    public int getNombreRoues() {
        return 4;
    }
}
