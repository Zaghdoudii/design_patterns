package com.example.observer.newsletter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Représente une notification envoyée à un abonné.
 */
public class Notification {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final String destinataire;
    private final String emailDestinataire;
    private final Article article;
    private final LocalDateTime dateEnvoi;
    private final boolean lue;

    public Notification(String destinataire, String emailDestinataire, Article article) {
        this.destinataire = destinataire;
        this.emailDestinataire = emailDestinataire;
        this.article = article;
        this.dateEnvoi = LocalDateTime.now();
        this.lue = false;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public String getEmailDestinataire() {
        return emailDestinataire;
    }

    public Article getArticle() {
        return article;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public String getDateEnvoiFormatee() {
        return dateEnvoi.format(FORMATTER);
    }

    public boolean isLue() {
        return lue;
    }

    @Override
    public String toString() {
        return String.format("Notification pour %s <%s>: %s",
                destinataire, emailDestinataire, article.getTitre());
    }
}
