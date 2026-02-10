package com.example.decorator.cafe;

/**
 * Interface Component du pattern Decorator.
 * Definit le contrat commun pour toutes les boissons.
 */
public interface Boisson {

    /**
     * Retourne la description de la boisson.
     */
    String getDescription();

    /**
     * Retourne le prix de la boisson.
     */
    double getPrix();
}
