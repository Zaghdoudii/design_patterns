package com.example.adapter.media;

/**
 * Adaptateur qui permet d'utiliser différents lecteurs
 * via l'interface LecteurAudio commune.
 */
public class AdaptateurMedia implements LecteurAudio {

    private final String format;
    private LecteurVlc lecteurVlc;
    private LecteurMp4 lecteurMp4;

    public AdaptateurMedia(String format) {
        this.format = format.toLowerCase();
        if (this.format.equals("vlc")) {
            this.lecteurVlc = new LecteurVlc();
        } else if (this.format.equals("mp4")) {
            this.lecteurMp4 = new LecteurMp4();
        }
    }

    @Override
    public String jouer(String fichier) {
        return switch (format) {
            case "vlc" -> lecteurVlc.lireVlc(fichier);
            case "mp4" -> lecteurMp4.playMp4(fichier);
            default -> "Format non supporté: " + format;
        };
    }
}
