package com.example.decorator.cafe;

/**
 * Concrete Decorator : ajoute du sucre a la boisson.
 */
public class SucreDecorator extends BoissonDecorator {

    public SucreDecorator(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " + Sucre";
    }

    @Override
    public double getPrix() {
        return boisson.getPrix() + 0.20;
    }
}
