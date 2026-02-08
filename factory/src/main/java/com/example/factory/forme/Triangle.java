package com.example.factory.forme;

/**
 * Implémentation d'un triangle.
 */
public class Triangle implements Forme {

    private final double base;
    private final double hauteur;

    public Triangle(double base, double hauteur) {
        this.base = base;
        this.hauteur = hauteur;
    }

    @Override
    public String dessiner() {
        return "Dessin d'un triangle de base " + base + " et hauteur " + hauteur;
    }

    @Override
    public double calculerSurface() {
        return (base * hauteur) / 2;
    }
}
