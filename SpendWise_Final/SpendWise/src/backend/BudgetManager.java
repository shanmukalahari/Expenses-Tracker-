package backend;

import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;

/** Holds one monthly spending limit per category. */
public class BudgetManager {

    private final Map<String, Double> limits = new TreeMap<>();

    /** Adds a budget, or replaces the existing one for that category. */
    public void setBudget(String category, double limit) {
        if (category == null || category.trim().isEmpty() || !(limit > 0)) {
            throw new IllegalArgumentException("Budget needs a category and a positive limit.");
        }
        limits.put(category.trim(), limit);
    }

    public boolean removeBudget(String category) {
        return limits.remove(category) != null;
    }

    public Map<String, Double> getBudgets() {
        return new TreeMap<>(limits);
    }

    public double getTotalBudget() {
        double total = 0;
        for (double v : limits.values()) total += v;
        return total;
    }

    /** Expenses in the given category during the current calendar month. */
    public double getSpentThisMonth(TransactionManager manager, String category) {
        LocalDate now = LocalDate.now();
        double spent = 0;
        for (Transaction t : manager.getAllTransactions()) {
            if (t.getType().equalsIgnoreCase("Expense")
                    && t.getCategory().equalsIgnoreCase(category)
                    && t.getDate() != null
                    && t.getDate().getYear() == now.getYear()
                    && t.getDate().getMonthValue() == now.getMonthValue()) {
                spent += t.getAmount();
            }
        }
        return spent;
    }

    /** Spent this month across every category that has a budget. */
    public double getTotalSpentThisMonth(TransactionManager manager) {
        double spent = 0;
        for (String category : limits.keySet()) spent += getSpentThisMonth(manager, category);
        return spent;
    }
}
