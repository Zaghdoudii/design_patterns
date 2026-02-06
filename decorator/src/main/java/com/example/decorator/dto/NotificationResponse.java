package com.example.decorator.dto;

/**
 * DTO pour la réponse d'envoi de notification.
 */
public record NotificationResponse(
        String message,
        String channels,
        String deliveryLog,
        boolean allDelivered
) {}
