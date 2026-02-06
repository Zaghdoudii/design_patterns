package com.example.decorator.dto;

/**
 * DTO pour la réponse de commande de boisson.
 */
public record BeverageOrderResponse(
        String name,
        String description,
        double totalCost,
        int totalCalories,
        String receipt
) {}
