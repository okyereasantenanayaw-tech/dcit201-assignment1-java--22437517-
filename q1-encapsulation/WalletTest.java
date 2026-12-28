// Name: Nana Yaw Okyere-Asante
// Student ID: 22437517
// Question 1 (Encapsulation): tests every MoMoWallet requirement, including failures.
public class WalletTest {
    private static void check(String label, Object actual, Object expected) {
        String status = actual.equals(expected) ? "PASS" : "FAIL";
        System.out.println(status + " | " + label + " -> " + actual);
    }

    private static void expectRejected(String label, String phone, String pin) {
        try {
            new MoMoWallet("Test User", phone, pin);
            System.out.println("FAIL | " + label + " was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS | " + label + " -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("--- Starting state ---");
        check("starting balance", ama.getBalance(), 0.0);
        check("owner name", ama.getOwnerName(), "Ama Mensah");
        check("phone number", ama.getPhoneNumber(), "0241234567");
        check("masked phone", ama.getMaskedPhone(), "024****567");
        check("daily limit", MoMoWallet.DAILY_LIMIT, 5000.0);

        System.out.println("--- Deposits ---");
        check("deposit 8000", ama.deposit(8000), true);
        check("deposit 0", ama.deposit(0), false);
        check("deposit -50", ama.deposit(-50), false);

        System.out.println("--- Withdrawals ---");
        check("wrong PIN", ama.withdraw(100, "0000"), false);
        check("withdraw 0", ama.withdraw(0, "1234"), false);
        check("withdraw -10", ama.withdraw(-10, "1234"), false);
        check("withdraw 1000", ama.withdraw(1000, "1234"), true);
        check("balance", ama.getBalance(), 7000.0);

        System.out.println("--- Transfers ---");
        check("transfer 500 to Kofi", ama.transfer(kofi, 500, "1234"), true);
        check("Kofi's balance", kofi.getBalance(), 500.0);
        check("wrong PIN transfer", ama.transfer(kofi, 100, "0000"), false);
        check("null receiver", ama.transfer(null, 100, "1234"), false);
        check("same wallet", ama.transfer(ama, 100, "1234"), false);

        System.out.println("--- Balance and daily limit ---");
        check("Kofi withdraws 600 with 500", kofi.withdraw(600, "5678"), false);
        // Ama has used 1500 of the limit (1000 withdrawn + 500 transferred).
        check("withdraw 3500.01 (over limit)", ama.withdraw(3500.01, "1234"), false);
        check("withdraw 3500 (reaches limit)", ama.withdraw(3500, "1234"), true);
        check("withdraw 1 after limit", ama.withdraw(1, "1234"), false);
        check("transfer 1 after limit", ama.transfer(kofi, 1, "1234"), false);
        check("Ama's balance", ama.getBalance(), 3000.0);
        check("Ama's transaction count", ama.getTransactionCount(), 4);
        check("Kofi's transaction count", kofi.getTransactionCount(), 1);

        System.out.println("--- PIN change ---");
        check("wrong old PIN", ama.changePin("0000", "4321"), false);
        check("3-digit new PIN", ama.changePin("1234", "432"), false);
        check("non-digit new PIN", ama.changePin("1234", "43a1"), false);
        check("valid change", ama.changePin("1234", "4321"), true);
        check("old PIN no longer works", ama.changePin("1234", "1111"), false);
        check("new PIN works", ama.changePin("4321", "2468"), true);

        System.out.println("--- Invalid construction ---");
        expectRejected("phone too short", "024123", "1234");
        expectRejected("phone not starting with 0", "2412345678", "1234");
        expectRejected("phone with letters", "02412345ab", "1234");
        expectRejected("null phone", null, "1234");
        expectRejected("3-digit PIN", "0241234567", "123");
        expectRejected("non-digit PIN", "0241234567", "12ab");

        System.out.println("--- Final wallets ---");
        System.out.println(ama);
        System.out.println(kofi);
    }
}