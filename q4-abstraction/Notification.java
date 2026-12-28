// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 4 (Abstraction): the common behaviour of every notification.
import java.util.Locale;
import java.util.Objects;

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient; // may be invalid; checked when sending
        this.message = Objects.requireNonNull(message, "message");
    }

    public String getRecipient() { return recipient; }

    public String getMessage() { return message; }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format(Locale.US, "%s to %s: %s | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}