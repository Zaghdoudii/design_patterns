package com.example.decorator.cafe;

/**
 * Concrete Decorator : ajoute de la chantilly a la boisson.
 */
public class ChantillyDecorator extends BoissonDecorator {

    public ChantillyDecorator(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + " + Chantilly";
    }

    @Override
    public double getPrix() {
        return boisson.getPrix() + 0.70;
    }
}
