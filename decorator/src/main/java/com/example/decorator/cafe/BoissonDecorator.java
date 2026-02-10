package com.example.decorator.cafe;

/**
 * Decorator abstrait pour les boissons.
 * Contient une reference vers la boisson decoree.
 */
public abstract class BoissonDecorator implements Boisson {

    protected final Boisson boisson;

    public BoissonDecorator(Boisson boisson) {
        this.boisson = boisson;
    }

    @Override
    public String getDescription() {
        return boisson.getDescription();
    }

    @Override
    public double getPrix() {
        return boisson.getPrix();
    }
}
