package com.example.decorator.model.coffee;

/**
 * CONCRETE DECORATOR : Chantilly (Whipped Cream)
 *
 * Ajoute de la crème chantilly à n'importe quelle boisson.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteDecorator → Ajoute des responsabilités au component.
 *
 * La chantilly est un ingrédient premium, plus cher et plus calorique.
 */
public class WhippedCreamDecorator extends BeverageDecorator {

    private static final String INGREDIENT = "Chantilly";
    private static final double ADDITIONAL_COST = 0.70;
    private static final int ADDITIONAL_CALORIES = 100;

    public WhippedCreamDecorator(Beverage beverage) {
        super(beverage);
    }

    @Override
    public String getDescription() {
        return decoratedBeverage.getDescription() + " + " + INGREDIENT;
    }

    @Override
    public double getCost() {
        return decoratedBeverage.getCost() + ADDITIONAL_COST;
    }

    @Override
    public int getCalories() {
        return decoratedBeverage.getCalories() + ADDITIONAL_CALORIES;
    }
}
