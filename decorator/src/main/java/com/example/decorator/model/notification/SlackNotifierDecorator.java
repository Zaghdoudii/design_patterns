package com.example.decorator.model.notification;

/**
 * CONCRETE DECORATOR : Notification Slack
 *
 * Ajoute la capacité d'envoyer des messages Slack au système.
 *
 * RÔLE DANS LE PATTERN :
 * ──────────────────────
 * ConcreteDecorator → Ajoute le canal Slack aux notifications.
 *
 * Slack est un outil de communication d'équipe populaire.
 * Ce décorateur permet d'intégrer les notifications dans les workflows d'équipe.
 */
public class SlackNotifierDecorator extends NotifierDecorator {

    private static final String CHANNEL = "Slack";
    private final String slackChannel;

    public SlackNotifierDecorator(Notifier notifier) {
        this(notifier, "#general");
    }

    public SlackNotifierDecorator(Notifier notifier, String slackChannel) {
        super(notifier);
        this.slackChannel = slackChannel;
    }

    @Override
    public String send(String message) {
        String previousResult = super.send(message);
        String slackResult = String.format("[SLACK] Envoi sur %s : \"%s\"", slackChannel, message);
        this.channelDelivered = true;

        return previousResult + "\n" + slackResult;
    }

    @Override
    public String getChannels() {
        return wrappedNotifier.getChannels() + ", " + CHANNEL;
    }
}
