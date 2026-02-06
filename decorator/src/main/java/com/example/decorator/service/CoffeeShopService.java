package com.example.decorator.service;

import com.example.decorator.dto.BeverageOrderResponse;
import com.example.decorator.dto.MenuResponse;
import com.example.decorator.dto.MenuResponse.MenuItem;
import com.example.decorator.model.coffee.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service métier pour la gestion des commandes de café.
 *
 * Ce service démontre l'utilisation pratique du pattern Decorator :
 * - Création de boissons personnalisées
 * - Composition dynamique d'ingrédients
 * - Calcul automatique du prix et des calories
 */
@Service
public class CoffeeShopService {

    /**
     * Crée une boisson personnalisée en appliquant les décorateurs demandés.
     *
     * @param baseType   type de boisson de base ("espresso" ou "latte")
     * @param addMilk    ajouter du lait
     * @param addSugar   ajouter du sucre
     * @param addWhipped ajouter de la chantilly
     * @param addCaramel ajouter du caramel
     * @return la boisson décorée
     */
    public Beverage createCustomBeverage(String baseType, boolean addMilk,
                                         boolean addSugar, boolean addWhipped,
                                         boolean addCaramel) {

        // 1. Créer la boisson de base (ConcreteComponent)
        Beverage beverage = createBaseBeverage(baseType);

        // 2. Appliquer les décorateurs selon les choix du client
        //    Chaque décorateur enveloppe la boisson précédente
        if (addMilk) {
            beverage = new MilkDecorator(beverage);
        }
        if (addSugar) {
            beverage = new SugarDecorator(beverage);
        }
        if (addWhipped) {
            beverage = new WhippedCreamDecorator(beverage);
        }
        if (addCaramel) {
            beverage = new CaramelDecorator(beverage);
        }

        return beverage;
    }

    /**
     * Crée une boisson de base selon le type demandé.
     */
    private Beverage createBaseBeverage(String type) {
        return switch (type.toLowerCase()) {
            case "latte" -> new Latte();
            default -> new Espresso();
        };
    }

    /**
     * Génère une réponse complète pour une commande.
     */
    public BeverageOrderResponse createOrderResponse(String name, Beverage beverage) {
        String receipt = generateReceipt(beverage);
        return new BeverageOrderResponse(
                name,
                beverage.getDescription(),
                beverage.getCost(),
                beverage.getCalories(),
                receipt
        );
    }

    /**
     * Génère le reçu pour une boisson.
     */
    public String generateReceipt(Beverage beverage) {
        return String.format("""
                ╔══════════════════════════════════════╗
                ║       COFFEE SHOP - REÇU             ║
                ╠══════════════════════════════════════╣
                ║ Article: %-27s ║
                ║ Calories: %-26d ║
                ╠══════════════════════════════════════╣
                ║ TOTAL: %29.2f€ ║
                ╚══════════════════════════════════════╝
                """,
                beverage.getDescription(),
                beverage.getCalories(),
                beverage.getCost()
        );
    }

    /**
     * Retourne quelques exemples de commandes prédéfinies.
     */
    public List<BeverageOrderResponse> getExampleOrders() {
        List<BeverageOrderResponse> orders = new ArrayList<>();

        // Exemple 1: Espresso simple
        Beverage simple = new Espresso();
        orders.add(createOrderResponse("Simple Espresso", simple));

        // Exemple 2: Latte avec sucre
        Beverage latteWithSugar = new SugarDecorator(new Latte());
        orders.add(createOrderResponse("Latte sucré", latteWithSugar));

        // Exemple 3: Espresso complet (tous les extras)
        Beverage fullyLoaded = new CaramelDecorator(
                new WhippedCreamDecorator(
                        new SugarDecorator(
                                new MilkDecorator(
                                        new Espresso()
                                )
                        )
                )
        );
        orders.add(createOrderResponse("Espresso Deluxe", fullyLoaded));

        // Exemple 4: Double sucre
        Beverage doubleSugar = new SugarDecorator(
                new SugarDecorator(new Espresso())
        );
        orders.add(createOrderResponse("Espresso double sucre", doubleSugar));

        return orders;
    }

    /**
     * Retourne le menu avec les prix.
     */
    public MenuResponse getMenu() {
        return new MenuResponse(
                List.of(
                        new MenuItem("Espresso", "Café concentré italien", 1.99, 5),
                        new MenuItem("Latte", "Espresso avec lait chaud", 2.99, 120)
                ),
                List.of(
                        new MenuItem("Lait", "Lait entier", 0.50, 60),
                        new MenuItem("Sucre", "Sucre blanc", 0.20, 30),
                        new MenuItem("Chantilly", "Crème fouettée", 0.70, 100),
                        new MenuItem("Caramel", "Sirop de caramel", 0.60, 50)
                )
        );
    }
}
