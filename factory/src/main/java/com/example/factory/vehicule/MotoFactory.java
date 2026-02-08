package com.example.factory.vehicule;

/**
 * Factory concrète pour créer des motos.
 */
public class MotoFactory extends VehiculeFactory {

    @Override
    public Vehicule creerVehicule() {
        return new Moto();
    }
}
