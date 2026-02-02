import java.util.ArrayList;

public class Transaction {

    private ArrayList<String> history;

    // Constructor
    public Transaction() {
        history = new ArrayList<>();
    }

    // Add a transaction record
    public void addTransaction(String record) {
        history.add(record);
    }

    // Display transaction history
    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions performed yet.");
        } else {
            System.out.println("\n----- Transaction History -----");
            for (String record : history) {
                System.out.println(record);
            }
        }
    }
}
