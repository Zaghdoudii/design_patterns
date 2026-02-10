package com.example.decorator;

import com.example.decorator.cafe.*;

/**
 * Application principale demontrant le Design Pattern Decorator.
 */
public class DecoratorApplication {

    public static void main(String[] args) {
        System.out.println("=== Demo du Pattern Decorator ===\n");

        // Boisson simple
        Boisson espresso = new Espresso();
        afficherBoisson(espresso);

        // Espresso avec lait
        Boisson espressoLait = new LaitDecorator(new Espresso());
        afficherBoisson(espressoLait);

        // Latte avec sucre et chantilly
        Boisson latteComplet = new ChantillyDecorator(
                new SucreDecorator(
                        new Latte()
                )
        );
        afficherBoisson(latteComplet);

        // Espresso avec tout
        Boisson espressoComplet = new ChantillyDecorator(
                new SucreDecorator(
                        new LaitDecorator(
                                new Espresso()
                        )
                )
        );
        afficherBoisson(espressoComplet);
    }

    private static void afficherBoisson(Boisson boisson) {
        System.out.printf("%s -> %.2f EUR%n",
                boisson.getDescription(),
                boisson.getPrix());
    }
}
