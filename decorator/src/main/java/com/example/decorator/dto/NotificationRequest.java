package com.example.decorator.dto;

/**
 * DTO pour la requête d'envoi de notification.
 */
public record NotificationRequest(
        String message,
        boolean useSms,
        boolean useSlack,
        boolean usePush
) {}
