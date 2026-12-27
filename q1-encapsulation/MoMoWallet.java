
/*
 * Name: Obeng George Junior
 * Student ID: 22464245
 * Question: 1 - Encapsulation
 */

public class MoMoWallet {

    // I declare the wallet fields as private to protect the data
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // I declare the daily withdrawal limit as a constant
    public static final double DAILY_LIMIT = 5000.0;

    // I create a constructor to initialize the wallet
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {

        // I validate the phone number
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        // I validate the PIN
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    // I use this method to deposit money into the wallet
    public boolean deposit(double amount) {

        if (amount <= 0) {
            return false;
        }

        balance += amount;
        transactionCount++;

        return true;
    }

    // I use this method to withdraw money from the wallet
    public boolean withdraw(double amount, String pin) {

        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }

        if (amount <= 0 || amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }

    // I use this method to transfer money to another wallet
    public boolean transfer(MoMoWallet to, double amount, String pin) {

        // I reject null receivers and transfers to the same wallet
        if (to == null || to == this) {
            return false;
        }

        // I use my withdraw and the receiver's deposit methods
        if (withdraw(amount, pin)) {
            if (to.deposit(amount)) {
                return true;
            }
        }

        return false;
    }

    // I use this method to change the wallet PIN
    public boolean changePin(String oldPin, String newPin) {

        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }

        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }

        this.pin = newPin;

        return true;
    }

    // I provide getters to access the wallet information
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // I mask part of the phone number for privacy
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3)
                + "****"
                + phoneNumber.substring(7);
    }

    // I override toString to display the wallet information
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}
