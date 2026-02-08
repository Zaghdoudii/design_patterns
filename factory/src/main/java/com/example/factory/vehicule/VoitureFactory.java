package com.example.factory.vehicule;

/**
 * Factory concrète pour créer des voitures.
 */
public class VoitureFactory extends VehiculeFactory {

    @Override
    public Vehicule creerVehicule() {
        return new Voiture();
    }
}
