package backend;

import java.util.ArrayList;

public class TransactionManager implements Searchable {

    // Stores all transactions
    private ArrayList<Transaction> transactions = new ArrayList<>();

    // Add a transaction
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    // Display all transactions
    public void displayTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println("--------------------");
            System.out.println("ID: " + t.getId());
            System.out.println("Type: " + t.getType());
            System.out.println("Amount: " + t.getAmount());
            System.out.println("Category: " + t.getCategory());
            System.out.println("Date: " + t.getDate());
            System.out.println("Description: " + t.getDescription());
        }
    }

    // Delete a transaction
    public boolean deleteTransaction(int id) {

        for (Transaction t : transactions) {
            if (t.getId() == id) {
                transactions.remove(t);
                System.out.println("Transaction deleted successfully!");
                return true;
            }
        }

        System.out.println("Transaction not found.");
        return false;
    }

    // Find transaction using ID
    public Transaction findTransactionById(int id) {

        for (Transaction t : transactions) {
            if (t.getId() == id) {
                return t;
            }
        }

        return null;
    }

    // Edit an existing transaction
    public boolean editTransaction(int id, double amount,
                                   String category,
                                   java.time.LocalDate date,
                                   String description) {

        Transaction t = findTransactionById(id);

        if (t != null) {

            t.setAmount(amount);
            t.setCategory(category);
            t.setDate(date);
            t.setDescription(description);

            System.out.println("Transaction updated successfully!");
            return true;
        }

        System.out.println("Transaction not found.");
        return false;
    }

    // Search transactions by category
    @Override
    public ArrayList<Transaction> searchByCategory(String category) {

        ArrayList<Transaction> result = new ArrayList<>();

        for (Transaction t : transactions) {

            if (t.getCategory().equalsIgnoreCase(category)) {
                result.add(t);
            }
        }

        return result;
    }

    // Search transactions by type
    @Override
    public ArrayList<Transaction> searchByType(String type) {

        ArrayList<Transaction> result = new ArrayList<>();

        for (Transaction t : transactions) {

            if (t.getType().equalsIgnoreCase(type)) {
                result.add(t);
            }
        }

        return result;
    }

    // Return all transactions for analytics
    public ArrayList<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

}
