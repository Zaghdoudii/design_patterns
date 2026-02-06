package com.example.decorator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale démontrant le Design Pattern Decorator.
 *
 * Cette application contient deux exemples concrets du pattern Decorator :
 * 1. Système de commande de café (Coffee Shop)
 * 2. Système de notification (Notification Service)
 *
 * Les deux exemples illustrent comment ajouter dynamiquement des comportements
 * à des objets sans modifier leurs classes d'origine.
 */
@SpringBootApplication
public class DecoratorApplication {

    public static void main(String[] args) {
        SpringApplication.run(DecoratorApplication.class, args);
    }
}
