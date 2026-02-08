package com.example.factory.forme;

/**
 * Implémentation d'un rectangle.
 */
public class Rectangle implements Forme {

    private final double largeur;
    private final double hauteur;

    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public String dessiner() {
        return "Dessin d'un rectangle de " + largeur + "x" + hauteur;
    }

    @Override
    public double calculerSurface() {
        return largeur * hauteur;
    }
}
