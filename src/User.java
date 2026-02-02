public class User {

    private String userId;
    private int pin;
    private double balance;

    // Constructor
    public User(String userId, int pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    // Getter for userId
    public String getUserId() {
        return userId;
    }

    // Validate PIN
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Get current balance
    public double getBalance() {
        return balance;
    }

    // Deposit amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw amount
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Transfer amount
    public boolean transfer(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
