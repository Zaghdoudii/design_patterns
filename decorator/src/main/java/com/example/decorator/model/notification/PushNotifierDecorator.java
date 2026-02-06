package com.example.decorator.model.notification;

/**
 * CONCRETE DECORATOR : Notification Push
 *
 * Ajoute la capacité d'envoyer des notifications push au système.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteDecorator → Ajoute le canal Push aux notifications.
 *
 * ILLUSTRATION DU PRINCIPE OPEN/CLOSED :
 * ──────────────────────────────────────
 * Ce décorateur a été ajouté SANS modifier :
 * - EmailNotifier
 * - SmsNotifierDecorator
 * - SlackNotifierDecorator
 *
 * On peut simplement empiler ce nouveau décorateur !
 */
public class PushNotifierDecorator extends NotifierDecorator {

    private static final String CHANNEL = "Push";
    private final String deviceToken;

    public PushNotifierDecorator(Notifier notifier) {
        this(notifier, "device-token-123");
    }

    public PushNotifierDecorator(Notifier notifier, String deviceToken) {
        super(notifier);
        this.deviceToken = deviceToken;
    }

    @Override
    public String send(String message) {
        String previousResult = super.send(message);
        String pushResult = String.format("[PUSH] Envoi au device %s : \"%s\"", deviceToken, message);
        this.channelDelivered = true;

        return previousResult + "\n" + pushResult;
    }

    @Override
    public String getChannels() {
        return wrappedNotifier.getChannels() + ", " + CHANNEL;
    }
}
