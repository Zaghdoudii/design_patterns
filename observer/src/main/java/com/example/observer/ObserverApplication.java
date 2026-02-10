package com.example.observer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale démontrant le Design Pattern Observer.
 *
 * Le pattern Observer définit une dépendance un-à-plusieurs entre objets,
 * de sorte que lorsqu'un objet (Subject) change d'état, tous ses dépendants
 * (Observers) sont notifiés et mis à jour automatiquement.
 *
 * Exemples inclus:
 * - Météo: Station météo avec différents affichages réactifs
 * - Newsletter: Système d'abonnement avec notifications aux abonnés
 */
@SpringBootApplication
public class ObserverApplication {

    public static void main(String[] args) {
        SpringApplication.run(ObserverApplication.class, args);
    }
}
