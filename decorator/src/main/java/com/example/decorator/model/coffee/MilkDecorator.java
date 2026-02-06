package com.example.decorator.model.coffee;

/**
 * CONCRETE DECORATOR : Lait
 *
 * Ajoute du lait à n'importe quelle boisson.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteDecorator → Ajoute des responsabilités au component.
 *
 * EXEMPLE D'UTILISATION :
 * ───────────────────────
 *   Beverage coffee = new MilkDecorator(new Espresso());
 *   // coffee.getDescription() → "Espresso + Lait"
 *   // coffee.getCost()        → 1.99 + 0.50 = 2.49
 */
public class MilkDecorator extends BeverageDecorator {

    private static final String INGREDIENT = "Lait";
    private static final double ADDITIONAL_COST = 0.50;
    private static final int ADDITIONAL_CALORIES = 60;

    public MilkDecorator(Beverage beverage) {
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
