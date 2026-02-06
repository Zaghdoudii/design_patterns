package com.example.decorator.model.notification;

/**
 * CONCRETE COMPONENT : Notification par Email
 *
 * C'est le notificateur de base dans notre système.
 * L'email est le canal de notification par défaut.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteComponent → L'objet de base qui peut fonctionner seul
 *                     ou être enveloppé par des décorateurs.
 *
 * Dans un vrai système, cette classe contiendrait la logique
 * d'envoi d'emails (SMTP, SendGrid, etc.)
 */
public class EmailNotifier implements Notifier {

    private static final String CHANNEL = "Email";
    private boolean delivered = false;

    @Override
    public String send(String message) {
        String result = String.format("[EMAIL] Envoi à destinataire@example.com : \"%s\"", message);
        this.delivered = true;
        return result;
    }

    @Override
    public String getChannels() {
        return CHANNEL;
    }

    @Override
    public boolean isDelivered() {
        return delivered;
    }
}
