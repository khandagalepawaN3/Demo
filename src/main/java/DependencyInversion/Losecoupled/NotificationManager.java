package DependencyInversion.Losecoupled;

public class NotificationManager {
    MessageSender sender;

    public NotificationManager(MessageSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message) {
        sender.sendMessage(message);
    }
}
