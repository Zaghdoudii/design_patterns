package com.example.adapter.media;

/**
 * Lecteur VLC externe avec sa propre interface.
 * C'est une classe "Adaptee" - elle a une interface différente.
 */
public class LecteurVlc {

    /**
     * Méthode spécifique à VLC pour lire un fichier.
     * @param nomFichier le fichier à lire
     * @return message de lecture VLC
     */
    public String lireVlc(String nomFichier) {
        return "VLC lit le fichier: " + nomFichier;
    }
}
