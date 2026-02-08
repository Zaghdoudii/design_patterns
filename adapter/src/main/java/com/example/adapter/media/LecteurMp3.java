package com.example.adapter.media;

/**
 * Lecteur MP3 natif qui implémente directement LecteurAudio.
 */
public class LecteurMp3 implements LecteurAudio {

    @Override
    public String jouer(String fichier) {
        return "Lecture MP3: " + fichier;
    }
}
