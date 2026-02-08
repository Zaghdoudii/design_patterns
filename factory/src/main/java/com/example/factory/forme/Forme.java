package com.example.factory.forme;

/**
 * Interface représentant une forme géométrique.
 * Chaque forme peut être dessinée et calculer sa surface.
 */
public interface Forme {

    /**
     * Dessine la forme.
     * @return description du dessin
     */
    String dessiner();

    /**
     * Calcule la surface de la forme.
     * @return la surface
     */
    double calculerSurface();
}
