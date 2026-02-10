package com.example.decorator.cafe;

/**
 * Concrete Decorator : ajoute du lait a la boisson.
 */
public class LaitDecorator extends BoissonDecorator {

    public LaitDecorator(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " + Lait";
    }

    @Override
    public double getPrix() {
        return boisson.getPrix() + 0.50;
    }
}
