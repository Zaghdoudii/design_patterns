package com.example.observer.newsletter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Représente un article de la newsletter.
 */
public class Article {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String titre;
    private final String contenu;
    private final String auteur;
    private final String categorie;
    private final LocalDateTime datePublication;

    public Article(String titre, String contenu, String auteur, String categorie) {
        this.titre = titre;
        this.contenu = contenu;
        this.auteur = auteur;
        this.categorie = categorie;
        this.datePublication = LocalDateTime.now();
    }

    public String getTitre() {
        return titre;
    }

    public String getContenu() {
        return contenu;
    }

    public String getAuteur() {
        return auteur;
    }

    public String getCategorie() {
        return categorie;
    }

    public LocalDateTime getDatePublication() {
        return datePublication;
    }

    public String getDatePublicationFormatee() {
        return datePublication.format(FORMATTER);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - par %s (%s)",
                categorie, titre, auteur, getDatePublicationFormatee());
    }
}
