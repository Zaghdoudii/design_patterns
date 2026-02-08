package com.example.factory.forme;

/**
 * Implémentation d'un cercle.
 */
public class Cercle implements Forme {

    private final double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public String dessiner() {
        return "Dessin d'un cercle de rayon " + rayon;
    }

    @Override
    public double calculerSurface() {
        return Math.PI * rayon * rayon;
    }
}
