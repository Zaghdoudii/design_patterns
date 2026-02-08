package com.example.factory.vehicule;

/**
 * Factory concrète pour créer des vélos.
 */
public class VeloFactory extends VehiculeFactory {

    @Override
    public Vehicule creerVehicule() {
        return new Velo();
    }
}
