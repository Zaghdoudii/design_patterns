package com.example.decorator.service;

import com.example.decorator.dto.ChannelsResponse;
import com.example.decorator.dto.ChannelsResponse.ChannelInfo;
import com.example.decorator.dto.NotificationResponse;
import com.example.decorator.model.notification.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service métier pour la gestion des notifications.
 *
 * Ce service démontre l'utilisation du pattern Decorator pour
 * créer des systèmes de notification multi-canaux configurables.
 */
@Service
public class NotificationService {

    /**
     * Crée un notificateur personnalisé avec les canaux demandés.
     *
     * @param useSms   activer les notifications SMS
     * @param useSlack activer les notifications Slack
     * @param usePush  activer les notifications Push
     * @return le notificateur configuré
     */
    public Notifier createCustomNotifier(boolean useSms, boolean useSlack, boolean usePush) {
        // 1. On commence toujours par le notificateur de base (email)
        Notifier notifier = new EmailNotifier();

        // 2. On empile les décorateurs selon la configuration
        if (useSms) {
            notifier = new SmsNotifierDecorator(notifier);
        }
        if (useSlack) {
            notifier = new SlackNotifierDecorator(notifier);
        }
        if (usePush) {
            notifier = new PushNotifierDecorator(notifier);
        }

        return notifier;
    }

    /**
     * Crée un notificateur avec des paramètres personnalisés.
     */
    public Notifier createAdvancedNotifier(String phoneNumber, String slackChannel, String deviceToken) {
        Notifier notifier = new EmailNotifier();

        if (phoneNumber != null && !phoneNumber.isBlank()) {
            notifier = new SmsNotifierDecorator(notifier, phoneNumber);
        }
        if (slackChannel != null && !slackChannel.isBlank()) {
            notifier = new SlackNotifierDecorator(notifier, slackChannel);
        }
        if (deviceToken != null && !deviceToken.isBlank()) {
            notifier = new PushNotifierDecorator(notifier, deviceToken);
        }

        return notifier;
    }

    /**
     * Envoie une notification et retourne un rapport.
     */
    public NotificationResponse sendNotification(Notifier notifier, String message) {
        String result = notifier.send(message);
        return new NotificationResponse(
                message,
                notifier.getChannels(),
                result,
                notifier.isDelivered()
        );
    }

    /**
     * Retourne des exemples de configurations de notification.
     */
    public List<NotificationResponse> getExamples() {
        List<NotificationResponse> examples = new ArrayList<>();

        // Exemple 1: Email uniquement
        Notifier emailOnly = new EmailNotifier();
        examples.add(new NotificationResponse(
                "Bienvenue sur notre plateforme !",
                emailOnly.getChannels(),
                emailOnly.send("Bienvenue sur notre plateforme !"),
                emailOnly.isDelivered()
        ));

        // Exemple 2: Email + SMS (alertes importantes)
        Notifier emailAndSms = new SmsNotifierDecorator(new EmailNotifier());
        examples.add(new NotificationResponse(
                "Votre mot de passe a été modifié",
                emailAndSms.getChannels(),
                emailAndSms.send("Votre mot de passe a été modifié"),
                emailAndSms.isDelivered()
        ));

        // Exemple 3: Email + Slack (notifications d'équipe)
        Notifier teamNotifier = new SlackNotifierDecorator(
                new EmailNotifier(),
                "#team-alerts"
        );
        examples.add(new NotificationResponse(
                "Nouveau déploiement en production",
                teamNotifier.getChannels(),
                teamNotifier.send("Nouveau déploiement en production"),
                teamNotifier.isDelivered()
        ));

        // Exemple 4: Tous les canaux (urgence maximale)
        Notifier fullNotifier = new PushNotifierDecorator(
                new SlackNotifierDecorator(
                        new SmsNotifierDecorator(
                                new EmailNotifier()
                        ),
                        "#incidents"
                )
        );
        examples.add(new NotificationResponse(
                "ALERTE: Serveur en panne !",
                fullNotifier.getChannels(),
                fullNotifier.send("ALERTE: Serveur en panne !"),
                fullNotifier.isDelivered()
        ));

        return examples;
    }

    /**
     * Retourne la liste des canaux disponibles.
     */
    public ChannelsResponse getAvailableChannels() {
        return new ChannelsResponse(
                List.of(
                        new ChannelInfo("Email", "Canal de base, toujours actif", true),
                        new ChannelInfo("SMS", "Messages texte directs", false),
                        new ChannelInfo("Slack", "Notifications d'équipe", false),
                        new ChannelInfo("Push", "Notifications mobile/navigateur", false)
                ),
                "Le canal Email est toujours inclus. Les autres canaux sont ajoutés via le pattern Decorator."
        );
    }
}
