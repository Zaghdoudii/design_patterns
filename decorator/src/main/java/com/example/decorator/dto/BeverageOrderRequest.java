package com.example.decorator.dto;

/**
 * DTO pour la requête de commande de boisson.
 */
public record BeverageOrderRequest(
        String baseType,
        boolean addMilk,
        boolean addSugar,
        boolean addWhipped,
        boolean addCaramel
) {}
