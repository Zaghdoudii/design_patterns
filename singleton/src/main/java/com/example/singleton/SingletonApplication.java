package com.example.singleton;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale démontrant le Design Pattern Singleton.
 *
 * Le pattern Singleton garantit qu'une classe n'a qu'une seule instance
 * et fournit un point d'accès global à cette instance.
 *
 * Exemples inclus:
 * - Configuration: Gestion centralisée de la configuration applicative
 * - Logger: Système de logging unique pour toute l'application
 */
@SpringBootApplication
public class SingletonApplication {

    public static void main(String[] args) {
        SpringApplication.run(SingletonApplication.class, args);
    }
}
