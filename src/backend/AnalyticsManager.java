package backend;

import java.util.Map;
import java.util.TreeMap;

public class AnalyticsManager {

    private TransactionManager manager;

    // Constructor
    public AnalyticsManager(TransactionManager manager) {
        this.manager = manager;
    }

    // Calculate total income
    public double getTotalIncome() {

        double total = 0;

        for (Transaction t : manager.getAllTransactions()) {
            if (t.getType().equalsIgnoreCase("Income")) {
                total += t.getAmount();
            }
        }

        return total;
    }

    // Calculate total expenses
    public double getTotalExpenses() {

        double total = 0;

        for (Transaction t : manager.getAllTransactions()) {
            if (t.getType().equalsIgnoreCase("Expense")) {
                total += t.getAmount();
            }
        }

        return total;
    }

    // Calculate remaining balance
    public double getBalance() {
        return getTotalIncome() - getTotalExpenses();
    }

    // Calculate savings percentage
    public double getSavingsPercentage() {

        double income = getTotalIncome();

        if (income == 0) {
            return 0;
        }

        return (getBalance() / income) * 100;
    }

    // Calculate category-wise expenses
    public Map<String, Double> getCategoryWiseExpenses() {

        Map<String, Double> categoryExpenses = new TreeMap<>();

        for (Transaction t : manager.getAllTransactions()) {

            if (t.getType().equalsIgnoreCase("Expense")) {

                String category = t.getCategory();

                double currentAmount =
                    categoryExpenses.getOrDefault(category, 0.0);

                categoryExpenses.put(
                    category,
                    currentAmount + t.getAmount()
                );
            }
        }

        return categoryExpenses;
    }

    // Calculate monthly expenses
    public Map<String, Double> getMonthlyExpenses() {

        Map<String, Double> monthlyExpenses = new TreeMap<>();

        for (Transaction t : manager.getAllTransactions()) {

            if (t.getType().equalsIgnoreCase("Expense")) {

                String month = t.getDate().getYear() + "-"
                    + String.format("%02d", t.getDate().getMonthValue());

                double currentAmount =
                    monthlyExpenses.getOrDefault(month, 0.0);

                monthlyExpenses.put(
                    month,
                    currentAmount + t.getAmount()
                );
            }
        }

        return monthlyExpenses;
    }

    // Find highest spending category
    public String getHighestSpendingCategory() {

        Map<String, Double> expenses =
            getCategoryWiseExpenses();

        String highestCategory = "No expenses yet";
        double highestAmount = 0;

        for (Map.Entry<String, Double> entry : expenses.entrySet()) {

            if (entry.getValue() > highestAmount) {
                highestAmount = entry.getValue();
                highestCategory = entry.getKey();
            }
        }

        return highestCategory;
    }
}

