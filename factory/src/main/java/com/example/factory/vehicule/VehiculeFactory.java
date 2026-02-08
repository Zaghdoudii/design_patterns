package com.example.factory.vehicule;

/**
 * Classe abstraite définissant la Factory Method pour créer des véhicules.
 *
 * Les sous-classes implémentent la méthode creerVehicule() pour
 * retourner le type de véhicule approprié.
 */
public abstract class VehiculeFactory {

    /**
     * Factory Method - à implémenter par les sous-classes.
     * @return un nouveau véhicule
     */
    public abstract Vehicule creerVehicule();

    /**
     * Méthode template qui utilise le véhicule créé.
     * @return description du véhicule
     */
    public String preparerVehicule() {
        Vehicule vehicule = creerVehicule();
        return vehicule.demarrer() + " (Roues: " + vehicule.getNombreRoues() + ")";
    }
}
