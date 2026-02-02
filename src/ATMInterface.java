import java.util.Scanner;

public class ATMInterface {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Predefined user (for simplicity)
        User user = new User("harshita123", 1234, 10000.0);
        Transaction transaction = new Transaction();
        ATMOperations atm = new ATMOperations(user, transaction);

        System.out.println("=================================");
        System.out.println("         WELCOME TO ATM           ");
        System.out.println("=================================");

        // Login
        System.out.print("Enter User ID: ");
        String enteredUserId = scanner.nextLine();

        System.out.print("Enter PIN: ");
        int enteredPin = scanner.nextInt();

        if (!user.getUserId().equals(enteredUserId) || !user.validatePin(enteredPin)) {
            System.out.println(" Invalid User ID or PIN. Access denied.");
            return;
        }

        System.out.println("\n Login successful!");

        int choice;

        do {
            System.out.println("\n------ ATM MENU ------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Quit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    atm.deposit();
                    break;
                case 3:
                    atm.withdraw();
                    break;
                case 4:
                    atm.transfer();
                    break;
                case 5:
                    atm.showTransactionHistory();
                    break;
                case 6:
                    System.out.println("Thank you for using the ATM.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
