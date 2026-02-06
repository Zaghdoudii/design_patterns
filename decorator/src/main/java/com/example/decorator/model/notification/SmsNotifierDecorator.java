package com.example.decorator.model.notification;

/**
 * CONCRETE DECORATOR : Notification SMS
 *
 * Ajoute la capacité d'envoyer des SMS au système de notification.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteDecorator → Ajoute le canal SMS aux notifications.
 *
 * EXEMPLE D'UTILISATION :
 * ───────────────────────
 *   Notifier notifier = new SmsNotifierDecorator(new EmailNotifier());
 *   notifier.send("Alerte !");
 *   // Envoie un email ET un SMS
 */
public class SmsNotifierDecorator extends NotifierDecorator {

    private static final String CHANNEL = "SMS";
    private final String phoneNumber;

    public SmsNotifierDecorator(Notifier notifier) {
        this(notifier, "+33 6 12 34 56 78");
    }

    public SmsNotifierDecorator(Notifier notifier, String phoneNumber) {
        super(notifier);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String send(String message) {
        // D'abord, on délègue au notificateur enveloppé
        String previousResult = super.send(message);

        // Puis on ajoute notre propre envoi SMS
        String smsResult = String.format("[SMS] Envoi au %s : \"%s\"", phoneNumber, message);
        this.channelDelivered = true;

        return previousResult + "\n" + smsResult;
    }

    @Override
    public String getChannels() {
        return wrappedNotifier.getChannels() + ", " + CHANNEL;
    }
}
