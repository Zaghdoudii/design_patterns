package com.example.decorator.controller;

import com.example.decorator.dto.AdvancedNotificationRequest;
import com.example.decorator.dto.ChannelsResponse;
import com.example.decorator.dto.NotificationRequest;
import com.example.decorator.dto.NotificationResponse;
import com.example.decorator.model.notification.Notifier;
import com.example.decorator.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour l'exemple Notification.
 *
 * Endpoints disponibles :
 * - GET  /api/notifications/examples      : Voir des exemples de notifications
 * - GET  /api/notifications/channels      : Voir les canaux disponibles
 * - POST /api/notifications/send          : Envoyer une notification personnalisée
 * - POST /api/notifications/send-advanced : Envoyer avec paramètres avancés
 */
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Retourne des exemples de notifications démontrant le pattern Decorator.
     *
     * GET /api/notifications/examples
     */
    @GetMapping("/examples")
    public List<NotificationResponse> getExamples() {
        return notificationService.getExamples();
    }

    /**
     * Liste les canaux de notification disponibles.
     *
     * GET /api/notifications/channels
     */
    @GetMapping("/channels")
    public ChannelsResponse getAvailableChannels() {
        return notificationService.getAvailableChannels();
    }

    /**
     * Envoie une notification personnalisée sur les canaux sélectionnés.
     *
     * POST /api/notifications/send
     *
     * Exemple de body JSON :
     * {
     *   "message": "Votre commande est prête !",
     *   "useSms": true,
     *   "useSlack": true,
     *   "usePush": false
     * }
     */
    @PostMapping("/send")
    public NotificationResponse sendNotification(@RequestBody NotificationRequest request) {
        Notifier notifier = notificationService.createCustomNotifier(
                request.useSms(),
                request.useSlack(),
                request.usePush()
        );

        return notificationService.sendNotification(notifier, request.message());
    }

    /**
     * Envoie une notification avec des paramètres avancés.
     *
     * POST /api/notifications/send-advanced
     *
     * Exemple de body JSON :
     * {
     *   "message": "Alerte critique !",
     *   "phoneNumber": "+33 6 00 00 00 00",
     *   "slackChannel": "#alerts",
     *   "deviceToken": "device-xyz-123"
     * }
     */
    @PostMapping("/send-advanced")
    public NotificationResponse sendAdvancedNotification(@RequestBody AdvancedNotificationRequest request) {
        Notifier notifier = notificationService.createAdvancedNotifier(
                request.phoneNumber(),
                request.slackChannel(),
                request.deviceToken()
        );

        return notificationService.sendNotification(notifier, request.message());
    }
}
