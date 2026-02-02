import java.util.Scanner;

public class ATMOperations {

    private User user;
    private Transaction transaction;
    private Scanner scanner;

    // Constructor
    public ATMOperations(User user, Transaction transaction) {
        this.user = user;
        this.transaction = transaction;
        this.scanner = new Scanner(System.in);
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Current Balance: ₹" + user.getBalance());
    }

    // Deposit money
    public void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = scanner.nextDouble();

        if (amount > 0) {
            user.deposit(amount);
            transaction.addTransaction("Deposited ₹" + amount);
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw money
    public void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = scanner.nextDouble();

        if (user.withdraw(amount)) {
            transaction.addTransaction("Withdrawn ₹" + amount);
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Transfer money
    public void transfer() {
        System.out.print("Enter amount to transfer: ₹");
        double amount = scanner.nextDouble();

        if (user.transfer(amount)) {
            transaction.addTransaction("Transferred ₹" + amount);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Show transaction history
    public void showTransactionHistory() {
        transaction.showHistory();
    }
}
