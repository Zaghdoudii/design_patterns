package com.example.adapter;

import com.example.adapter.media.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour l'adaptateur de lecteurs média.
 */
class MediaAdapterTest {

    @Test
    void testLecteurMp3Natif() {
        LecteurAudio lecteur = new LecteurMp3();
        String resultat = lecteur.jouer("chanson.mp3");

        assertTrue(resultat.contains("MP3"));
        assertTrue(resultat.contains("chanson.mp3"));
    }

    @Test
    void testAdaptateurVlc() {
        LecteurAudio lecteur = new AdaptateurMedia("vlc");
        String resultat = lecteur.jouer("video.vlc");

        assertTrue(resultat.contains("VLC"));
        assertTrue(resultat.contains("video.vlc"));
    }

    @Test
    void testAdaptateurMp4() {
        LecteurAudio lecteur = new AdaptateurMedia("mp4");
        String resultat = lecteur.jouer("film.mp4");

        assertTrue(resultat.contains("MP4"));
        assertTrue(resultat.contains("film.mp4"));
    }

    @Test
    void testFormatNonSupporte() {
        LecteurAudio lecteur = new AdaptateurMedia("avi");
        String resultat = lecteur.jouer("video.avi");

        assertTrue(resultat.contains("non supporté"));
    }

    @Test
    void testPolymorphisme() {
        LecteurAudio[] lecteurs = {
            new LecteurMp3(),
            new AdaptateurMedia("vlc"),
            new AdaptateurMedia("mp4")
        };

        for (LecteurAudio lecteur : lecteurs) {
            String resultat = lecteur.jouer("test.file");
            assertNotNull(resultat);
            assertFalse(resultat.isEmpty());
        }
    }
}
