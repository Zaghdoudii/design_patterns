package com.example.decorator.dto;

/**
 * DTO pour la requête d'envoi de notification avec paramètres avancés.
 */
public record AdvancedNotificationRequest(
        String message,
        String phoneNumber,
        String slackChannel,
        String deviceToken
) {}
