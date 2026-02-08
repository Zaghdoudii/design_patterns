package com.example.factory.vehicule;

/**
 * Implémentation d'une moto.
 */
public class Moto implements Vehicule {

    @Override
    public String demarrer() {
        return "La moto démarre avec un vrombissement";
    }

    @Override
    public int getNombreRoues() {
        return 2;
    }
}
