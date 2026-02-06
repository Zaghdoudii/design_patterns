package com.example.decorator.model.coffee;

/**
 * CONCRETE COMPONENT : Espresso
 *
 * Représente une boisson de base dans notre système.
 * C'est l'objet que nous allons "décorer" avec des ingrédients supplémentaires.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteComponent → L'objet de base qui peut être utilisé seul
 *                     ou être enveloppé par des décorateurs.
 */
public class Espresso implements Beverage {

    private static final String DESCRIPTION = "Espresso";
    private static final double COST = 1.99;
    private static final int CALORIES = 5;

    @Override
    public String getDescription() {
        return DESCRIPTION;
    }

    @Override
    public double getCost() {
        return COST;
    }

    @Override
    public int getCalories() {
        return CALORIES;
    }
}
