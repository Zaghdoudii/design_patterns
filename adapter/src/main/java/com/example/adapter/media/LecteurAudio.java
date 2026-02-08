package com.example.adapter.media;

/**
 * Interface standard pour lire de l'audio.
 * C'est l'interface cible utilisée par le client.
 */
public interface LecteurAudio {

    /**
     * Joue un fichier audio.
     * @param fichier le nom du fichier
     * @return message de lecture
     */
    String jouer(String fichier);
}
