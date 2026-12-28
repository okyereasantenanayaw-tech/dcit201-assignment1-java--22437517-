// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 4 (Abstraction): a free push notification that cannot be scheduled.
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Push"; }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null && token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() { return 0; }
}