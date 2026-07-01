package DependencyInversion.Highcoupled;

public class HighCoupled {
    NotificationEmail n;

    HighCoupled(){
        this.n = new NotificationEmail();
    }

    public void sendMessage(String message){
        n.sendEmailMessage(message);
    }
}
