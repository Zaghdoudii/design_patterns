package com.example.decorator.model.notification;

/**
 * ═══════════════════════════════════════════════════════════════════════════
 * EXEMPLE 2 : Système de Notification Multi-Canal
 * ═══════════════════════════════════════════════════════════════════════════
 *
 * Interface COMPONENT du pattern Decorator pour les notifications.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * Component → Définit l'interface commune pour le notificateur de base
 *             et tous les décorateurs.
 *
 * PROBLÈME RÉSOLU :
 * ─────────────────
 * Sans le pattern Decorator, pour combiner les canaux on aurait :
 * - EmailNotifier
 * - EmailAndSmsNotifier
 * - EmailAndSlackNotifier
 * - EmailAndSmsAndSlackNotifier
 * - ... (2^n combinaisons !)
 *
 * Avec le pattern Decorator, on empile les canaux dynamiquement.
 */
public interface Notifier {

    /**
     * Envoie une notification.
     *
     * @param message le message à envoyer
     * @return un résumé des actions effectuées (canaux utilisés)
     */
    String send(String message);

    /**
     * Retourne la liste des canaux de notification actifs.
     *
     * @return description des canaux (ex: "Email, SMS, Slack")
     */
    String getChannels();

    /**
     * Vérifie si la notification a été envoyée avec succès.
     *
     * @return true si tous les canaux ont réussi
     */
    boolean isDelivered();
}
