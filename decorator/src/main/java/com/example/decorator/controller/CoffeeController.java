package com.example.decorator.controller;

import com.example.decorator.dto.BeverageOrderRequest;
import com.example.decorator.dto.BeverageOrderResponse;
import com.example.decorator.dto.MenuResponse;
import com.example.decorator.model.coffee.Beverage;
import com.example.decorator.service.CoffeeShopService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour l'exemple Coffee Shop.
 *
 * Endpoints disponibles :
 * - GET  /api/coffee/examples : Voir des exemples de commandes
 * - GET  /api/coffee/menu     : Voir le menu (boissons de base et extras)
 * - POST /api/coffee/order    : Commander une boisson personnalisée
 */
@RestController
@RequestMapping("/api/coffee")
public class CoffeeController {

    private final CoffeeShopService coffeeShopService;

    public CoffeeController(CoffeeShopService coffeeShopService) {
        this.coffeeShopService = coffeeShopService;
    }

    /**
     * Retourne des exemples de commandes démontrant le pattern Decorator.
     *
     * GET /api/coffee/examples
     */
    @GetMapping("/examples")
    public List<BeverageOrderResponse> getExamples() {
        return coffeeShopService.getExampleOrders();
    }

    /**
     * Affiche le menu avec les prix.
     *
     * GET /api/coffee/menu
     */
    @GetMapping("/menu")
    public MenuResponse getMenu() {
        return coffeeShopService.getMenu();
    }

    /**
     * Commande une boisson personnalisée.
     *
     * POST /api/coffee/order
     *
     * Exemple de body JSON :
     * {
     *   "baseType": "espresso",
     *   "addMilk": true,
     *   "addSugar": true,
     *   "addWhipped": false,
     *   "addCaramel": true
     * }
     */
    @PostMapping("/order")
    public BeverageOrderResponse orderBeverage(@RequestBody BeverageOrderRequest request) {
        Beverage beverage = coffeeShopService.createCustomBeverage(
                request.baseType(),
                request.addMilk(),
                request.addSugar(),
                request.addWhipped(),
                request.addCaramel()
        );

        return coffeeShopService.createOrderResponse("Commande personnalisée", beverage);
    }
}
