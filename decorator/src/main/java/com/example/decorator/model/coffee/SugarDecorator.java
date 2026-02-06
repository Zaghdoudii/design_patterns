package com.example.decorator.model.coffee;

/**
 * CONCRETE DECORATOR : Sucre
 *
 * Ajoute du sucre à n'importe quelle boisson.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteDecorator → Ajoute des responsabilités au component.
 *
 * NOTE : On peut empiler plusieurs fois le même décorateur !
 *
 *   Beverage sweetCoffee = new SugarDecorator(
 *       new SugarDecorator(new Espresso())  // Double sucre !
 *   );
 */
public class SugarDecorator extends BeverageDecorator {

    private static final String INGREDIENT = "Sucre";
    private static final double ADDITIONAL_COST = 0.20;
    private static final int ADDITIONAL_CALORIES = 30;

    public SugarDecorator(Beverage beverage) {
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
