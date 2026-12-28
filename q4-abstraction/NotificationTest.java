// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 4 (Abstraction): tests sending, costs, validation and scheduling.
public class NotificationTest {
    private static void check(String label, boolean actual, boolean expected) {
        System.out.println((actual == expected ? "PASS" : "FAIL") + " | " + label + " -> " + actual);
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Your class starts at 8am."));
        service.add(new EmailNotification("ama@example.com",
                "Your assignment has been received and will be graded soon."));
        service.add(new PushNotification("tok_abc12345", "New grade posted"));
        service.add(new SmsNotification("12345", "This one has a bad number"));
        service.add(new SmsNotification("0209876543", "A".repeat(161)));

        System.out.println("--- sendAll ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- scheduleAll ---");
        service.scheduleAll("2027-01-15 09:00");

        System.out.println("--- Validation ---");
        check("phone not starting with 0", new SmsNotification("2412345678", "x").isValidRecipient(), false);
        check("phone with letters", new SmsNotification("02412345ab", "x").isValidRecipient(), false);
        check("email without @", new EmailNotification("ama.example.com", "x").isValidRecipient(), false);
        check("email with . only before @", new EmailNotification("ama.m@example", "x").isValidRecipient(), false);
        check("token of 11 characters", new PushNotification("tok_1234567", "x").isValidRecipient(), false);
        check("token of 12 characters", new PushNotification("tok_12345678", "x").isValidRecipient(), true);
        check("token with wrong prefix", new PushNotification("abc_12345678", "x").isValidRecipient(), false);

        Notification push = new PushNotification("tok_abc12345", "x");
        check("push is Schedulable", push instanceof Schedulable, false);

        System.out.println("--- SMS cost and preview boundaries ---");
        for (int length : new int[] {160, 161, 320, 321}) {
            Notification sms = new SmsNotification("0241234567", "B".repeat(length));
            System.out.printf("%d characters: GHS %.2f%n", length, sms.getCost());
        }
        System.out.println(new SmsNotification("0241234567", "C".repeat(30)).send());
        System.out.println(new SmsNotification("0241234567", "C".repeat(31)).send());

        System.out.println("--- Getters ---");
        System.out.println(push.getRecipient() + " / " + push.getMessage());
    }
}