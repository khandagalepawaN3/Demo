package DependencyInversion.Highcoupled;

public class ClientHC {
    public static void main(String[] args) {
        HighCoupled hcEmail = new HighCoupled();
        hcEmail.sendMessage("Email sent From HighCoupled class");
    }
}
