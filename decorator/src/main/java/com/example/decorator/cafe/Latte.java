package com.example.decorator.cafe;

/**
 * Concrete Component : Latte.
 * Boisson de base qui peut etre decoree.
 */
public class Latte implements Boisson {

    @Override
    public String getDescription() {
        return "Latte";
    }

    @Override
    public double getPrix() {
        return 2.49;
    }
}
