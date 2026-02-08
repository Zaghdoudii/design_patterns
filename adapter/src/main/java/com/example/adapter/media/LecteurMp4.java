package com.example.adapter.media;

/**
 * Lecteur MP4 externe avec sa propre interface.
 * C'est une classe "Adaptee" - elle a une interface différente.
 */
public class LecteurMp4 {

    /**
     * Méthode spécifique pour lire un MP4.
     * @param nom le fichier à lire
     * @return message de lecture MP4
     */
    public String playMp4(String nom) {
        return "Lecture video MP4: " + nom;
    }
}
