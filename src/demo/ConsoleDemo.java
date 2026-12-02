package demo;

import backend.Transaction;
import backend.Income;
import backend.Expense;
import backend.TransactionManager;
import backend.AnalyticsManager;
import backend.SpendingInsights;
import java.time.LocalDate;
import java.util.ArrayList;

/** Console-only test of the backend classes. Not used by the GUI app. */
public class ConsoleDemo {

    public static void main(String[] args) {

        // Create TransactionManager object
        TransactionManager manager = new TransactionManager();

        // Create an income transaction
        Income income1 = new Income(
            1, 15000, "Salary",
            LocalDate.of(2026, 11, 30),
            "Monthly salary"
        );

        // Create an expense transaction
        Expense expense1 = new Expense(
            2, 500, "Food",
            LocalDate.of(2026, 11, 30),
            "Lunch"
        );

        // Add transactions
        manager.addTransaction(income1);
        manager.addTransaction(expense1);

        // Display all transactions
        System.out.println("\nAll Transactions:");
        manager.displayTransactions();

        // Search by category
        System.out.println("\nFood Transactions:");

        ArrayList<Transaction> result =
            manager.searchByCategory("Food");

        for (Transaction t : result) {
            System.out.println(t.getId() + " - " +
                t.getCategory() + " - " + t.getAmount());
        }

        // Search by transaction type
        System.out.println("\nExpense Transactions:");

        ArrayList<Transaction> expenses =
            manager.searchByType("Expense");

        for (Transaction t : expenses) {
            System.out.println(t.getId() + " - " +
                t.getType() + " - " + t.getAmount());
        }

        // Edit transaction
        System.out.println("\nEditing Transaction:");

        manager.editTransaction(
            2, 700, "Food",
            LocalDate.of(2026, 11, 30),
            "Dinner"
        );

        // Display updated transactions
        System.out.println("\nAfter Editing:");
        manager.displayTransactions();

        // Test AnalyticsManager
        AnalyticsManager analytics =
            new AnalyticsManager(manager);

        System.out.println("\n===== ANALYTICS =====");

        System.out.println("Total Income: "
            + analytics.getTotalIncome());

        System.out.println("Total Expenses: "
            + analytics.getTotalExpenses());

        System.out.println("Balance: "
            + analytics.getBalance());

        System.out.println("Savings Percentage: "
            + analytics.getSavingsPercentage() + "%");

        System.out.println("Category-wise Expenses: "
            + analytics.getCategoryWiseExpenses());

        System.out.println("Monthly Expenses: "
            + analytics.getMonthlyExpenses());

        System.out.println("Highest Spending Category: "
            + analytics.getHighestSpendingCategory());


        // Test Smart Spending Insights
        SpendingInsights insights =
            new SpendingInsights(analytics);

        insights.generateInsights();


        // Delete transaction
        System.out.println("\nDeleting Transaction:");
        manager.deleteTransaction(1);

        // Display final transactions
        System.out.println("\nFinal Transactions:");
        manager.displayTransactions();
    }
}

