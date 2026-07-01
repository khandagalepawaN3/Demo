package DependencyInversion.Losecoupled;

public class ClientLC {
    public static void main(String[] args) {
        NotificationManager nm = new NotificationManager(new EmailSender());
        nm.sendNotification("You Got New Email");

        NotificationManager nm2 = new NotificationManager(new SmsSender());
        nm2.sendNotification("You Got New SMS");

    }
}
