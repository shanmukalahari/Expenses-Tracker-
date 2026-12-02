
package data;

import backend.AnalyticsManager;
import backend.BudgetManager;
import backend.TransactionManager;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class BackendDashboardData implements DashboardData {

    private TransactionManager manager;
    private AnalyticsManager analytics;
    private BudgetManager budgets;

    public BackendDashboardData(
            TransactionManager manager,
            AnalyticsManager analytics) {
        this(manager, analytics, new BudgetManager());
    }

    public BackendDashboardData(
            TransactionManager manager,
            AnalyticsManager analytics,
            BudgetManager budgets) {

        this.manager = manager;
        this.analytics = analytics;
        this.budgets = budgets;
    }

    // Total balance
    @Override
    public BigDecimal getTotalBalance() {
        return BigDecimal.valueOf(analytics.getBalance());
    }

    // Total income
    @Override
    public BigDecimal getTotalIncome() {
        return BigDecimal.valueOf(analytics.getTotalIncome());
    }

    // Total expenses
    @Override
    public BigDecimal getTotalExpenses() {
        return BigDecimal.valueOf(analytics.getTotalExpenses());
    }

    // Sum of all category budgets
    @Override
    public BigDecimal getMonthlyBudget() {
        return BigDecimal.valueOf(budgets.getTotalBudget());
    }

    // Expenses for the current month
    @Override
    public BigDecimal getMonthlySpent() {
        // Spending this month in the categories that have a budget
        return BigDecimal.valueOf(budgets.getTotalSpentThisMonth(manager));
    }

    // Monthly spending data
    @Override
    public Map<String, BigDecimal> getSpendingByMonth() {

        // Keys look like "2026-06" and are sorted oldest first; show the last 6
        List<Map.Entry<String, Double>> months =
                new ArrayList<>(analytics.getMonthlyExpenses().entrySet());
        int from = Math.max(0, months.size() - 6);

        Map<String, BigDecimal> result = new LinkedHashMap<>();
        for (Map.Entry<String, Double> entry : months.subList(from, months.size())) {
            YearMonth ym = YearMonth.parse(entry.getKey());
            result.put(
                ym.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH),
                BigDecimal.valueOf(entry.getValue())
            );
        }

        return result;
    }

    // Category-wise spending data
    @Override
    public Map<String, BigDecimal> getSpendingByCategory() {

        Map<String, BigDecimal> result = new TreeMap<>();

        for (Map.Entry<String, Double> entry :
                analytics.getCategoryWiseExpenses().entrySet()) {

            result.put(
                entry.getKey(),
                BigDecimal.valueOf(entry.getValue())
            );
        }

        return result;
    }

    // Recent transactions
    @Override
    public List<data.Transaction> getRecentTransactions(int limit) {

        List<backend.Transaction> transactions =
                manager.getAllTransactions();

        transactions.sort(
            Comparator.comparing(
                backend.Transaction::getDate,
                Comparator.nullsLast(Comparator.reverseOrder())
            )
        );

        List<data.Transaction> result = new ArrayList<>();

        for (backend.Transaction t : transactions) {

            if (result.size() >= limit) {
                break;
            }

            result.add(
                new data.Transaction(
                    t.getDate(),
                    t.getDescription(),
                    t.getCategory(),
                    t.getType().equalsIgnoreCase("Income"),
                    BigDecimal.valueOf(t.getAmount())
                )
            );
        }

        return result;
    }
}

