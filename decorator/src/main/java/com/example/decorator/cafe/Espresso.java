package com.example.decorator.cafe;

/**
 * Concrete Component : Espresso.
 * Boisson de base qui peut etre decoree.
 */
public class Espresso implements Boisson {

    @Override
    public String getDescription() {
        return "Espresso";
    }

    @Override
    public double getPrix() {
        return 1.99;
    }
}
