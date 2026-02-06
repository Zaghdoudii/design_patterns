package com.example.decorator.model.coffee;

/**
 * DECORATOR ABSTRAIT pour les boissons.
 *
 * Cette classe abstraite est la clé du pattern Decorator :
 *
 * 1. Elle IMPLÉMENTE l'interface Beverage (relation "EST UN")
 * 2. Elle CONTIENT une référence vers un Beverage (relation "A UN")
 * 3. Elle DÉLÈGUE les appels à l'objet enveloppé
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * Decorator → Maintient une référence vers un Component et définit
 *             une interface conforme à celle du Component.
 *
 * POURQUOI CETTE DOUBLE RELATION ?
 * ────────────────────────────────
 * - "EST UN" Beverage → permet de traiter uniformément les objets décorés
 * - "A UN" Beverage   → permet d'empiler plusieurs décorateurs
 */
public abstract class BeverageDecorator implements Beverage {

    /**
     * La boisson enveloppée (wrapped component).
     * Peut être une boisson de base OU une boisson déjà décorée.
     */
    protected final Beverage decoratedBeverage;

    /**
     * Constructeur du décorateur.
     *
     * @param beverage la boisson à décorer (ne peut pas être null)
     * @throws IllegalArgumentException si beverage est null
     */
    protected BeverageDecorator(Beverage beverage) {
        if (beverage == null) {
            throw new IllegalArgumentException("La boisson à décorer ne peut pas être null");
        }
        this.decoratedBeverage = beverage;
    }

    @Override
    public String getDescription() {
        return decoratedBeverage.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedBeverage.getCost();
    }

    @Override
    public int getCalories() {
        return decoratedBeverage.getCalories();
    }
}
