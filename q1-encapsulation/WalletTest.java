
/*
 * Name: Obeng George Junior
 * Student ID: 22464245
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        // I create two wallet objects
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "John Mensah", "0551234567", "5678");

        // I test the initial wallet details
        System.out.println("INITIAL DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // I test deposits
        System.out.println("\nDEPOSIT TESTS");
        System.out.println("Deposit 3000: " + wallet1.deposit(3000));
        System.out.println("Deposit 0: " + wallet1.deposit(0));
        System.out.println("Deposit -100: " + wallet1.deposit(-100));

        // I test withdrawals
        System.out.println("\nWITHDRAWAL TESTS");
        System.out.println("Withdraw 500: " + wallet1.withdraw(500, "1234"));
        System.out.println("Wrong PIN: " + wallet1.withdraw(100, "0000"));
        System.out.println("Insufficient balance: " + wallet1.withdraw(5000, "1234"));
        System.out.println("Negative amount: " + wallet1.withdraw(-50, "1234"));

        // I test the daily withdrawal limit
        System.out.println("\nDAILY LIMIT TEST");

MoMoWallet limitWallet =
    new MoMoWallet("Limit Test", "0201234567", "1111");

limitWallet.deposit(6000);

System.out.println("Withdraw 5000: "
    + limitWallet.withdraw(5000, "1111"));

System.out.println("Withdraw another 1: "
    + limitWallet.withdraw(1, "1111"));

        // I test transfers
        System.out.println("\nTRANSFER TESTS");
        System.out.println("Transfer 200: " + wallet1.transfer(wallet2, 200, "1234"));
        System.out.println("Transfer to null: " + wallet1.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + wallet1.transfer(wallet1, 100, "1234"));
        System.out.println("Transfer with wrong PIN: " + wallet1.transfer(wallet2, 100, "0000"));

        // I test changing the PIN
        System.out.println("\nCHANGE PIN TESTS");
        System.out.println("Correct PIN change: " + wallet1.changePin("1234", "4321"));
        System.out.println("Wrong old PIN: " + wallet1.changePin("1234", "1111"));
        System.out.println("Invalid new PIN: " + wallet1.changePin("4321", "123"));

        // I check whether the new PIN works
        System.out.println("Withdraw using new PIN: " + wallet1.withdraw(50, "4321"));

        // I test the getters
        System.out.println("\nGETTER TESTS");
        System.out.println("Owner: " + wallet1.getOwnerName());
        System.out.println("Phone: " + wallet1.getPhoneNumber());
        System.out.println("Masked phone: " + wallet1.getMaskedPhone());
        System.out.println("Balance: " + wallet1.getBalance());
        System.out.println("Transactions: " + wallet1.getTransactionCount());

        // I display the final wallet information
        System.out.println("\nFINAL WALLET DETAILS");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // I test invalid phone numbers
        System.out.println("\nCONSTRUCTOR TESTS");

        try {
            new MoMoWallet("Test User", "1234567890", "1234");
            System.out.println("Invalid phone: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone: PASSED");
        }

        // I test invalid PINs
        try {
            new MoMoWallet("Test User", "0241234567", "123");
            System.out.println("Invalid PIN: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN: PASSED");
        }
    }
}
