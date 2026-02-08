package com.example.factory.vehicule;

/**
 * Implémentation d'un vélo.
 */
public class Velo implements Vehicule {

    @Override
    public String demarrer() {
        return "Le vélo est prêt à pédaler";
    }

    @Override
    public int getNombreRoues() {
        return 2;
    }
}
