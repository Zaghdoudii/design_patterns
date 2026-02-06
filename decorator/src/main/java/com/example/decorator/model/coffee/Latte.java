package com.example.decorator.model.coffee;

/**
 * CONCRETE COMPONENT : Latte
 *
 * Autre boisson de base dans notre système.
 * Comme l'Espresso, elle peut être décorée avec des ingrédients.
 *
 * Un Latte est naturellement plus cher et plus calorique qu'un Espresso
 * car il contient déjà du lait.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteComponent → Implémentation concrète de Beverage.
 */
public class Latte implements Beverage {

    private static final String DESCRIPTION = "Latte";
    private static final double COST = 2.99;
    private static final int CALORIES = 120;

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
