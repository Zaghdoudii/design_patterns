package com.example.decorator.model.notification;

/**
 * DECORATOR ABSTRAIT pour les notifications.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * Decorator → Maintient une référence vers un Notifier et
 *             implémente la même interface.
 *
 * DIFFÉRENCE AVEC L'EXEMPLE COFFEE :
 * ──────────────────────────────────
 * - Coffee : les décorateurs ADDITIONNENT des valeurs (prix, calories)
 * - Notification : les décorateurs CUMULENT des actions (envoi sur plusieurs canaux)
 *
 * C'est une illustration importante : le pattern Decorator peut être utilisé
 * pour différents types de composition de comportements.
 */
public abstract class NotifierDecorator implements Notifier {

    /**
     * Le notificateur enveloppé.
     * Peut être le notificateur de base ou un autre décorateur.
     */
    protected final Notifier wrappedNotifier;

    /**
     * Indique si ce canal spécifique a réussi l'envoi.
     */
    protected boolean channelDelivered = false;

    /**
     * Constructeur du décorateur.
     *
     * @param notifier le notificateur à décorer
     * @throws IllegalArgumentException si notifier est null
     */
    protected NotifierDecorator(Notifier notifier) {
        if (notifier == null) {
            throw new IllegalArgumentException("Le notificateur à décorer ne peut pas être null");
        }
        this.wrappedNotifier = notifier;
    }

    @Override
    public String send(String message) {
        return wrappedNotifier.send(message);
    }

    @Override
    public String getChannels() {
        return wrappedNotifier.getChannels();
    }

    @Override
    public boolean isDelivered() {
        return wrappedNotifier.isDelivered() && channelDelivered;
    }
}
