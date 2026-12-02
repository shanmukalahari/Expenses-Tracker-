package data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Placeholder values. This is the only place the dashboard's numbers are written. */
public class SampleDashboardData implements DashboardData {

    @Override
    public BigDecimal getTotalBalance() {
        return money(25000);
    }

    @Override
    public BigDecimal getTotalIncome() {
        return money(35000);
    }

    @Override
    public BigDecimal getTotalExpenses() {
        return money(10000);
    }

    @Override
    public BigDecimal getMonthlyBudget() {
        return money(25000);
    }

    @Override
    public BigDecimal getMonthlySpent() {
        return money(10000);
    }

    @Override
    public Map<String, BigDecimal> getSpendingByMonth() {
        Map<String, BigDecimal> months = new LinkedHashMap<>();
        months.put("Jun", money(8200));
        months.put("Jul", money(9400));
        months.put("Aug", money(7600));
        months.put("Sep", money(11200));
        months.put("Oct", money(9100));
        months.put("Nov", money(10000));
        return months;
    }

    @Override
    public Map<String, BigDecimal> getSpendingByCategory() {
        Map<String, BigDecimal> categories = new LinkedHashMap<>();
        categories.put("Food", money(3500));
        categories.put("Shopping", money(2500));
        categories.put("Travel", money(1800));
        categories.put("Bills", money(1400));
        categories.put("Entertainment", money(800));
        return categories;
    }

    @Override
    public List<Transaction> getRecentTransactions(int limit) {
        List<Transaction> all = List.of(
            new Transaction(LocalDate.of(2026, 11, 28),
                    "Groceries", "Food", false, money(1500)),
            new Transaction(LocalDate.of(2026, 11, 27),
                    "Salary", "Income", true, money(25000)),
            new Transaction(LocalDate.of(2026, 11, 26),
                    "Movie", "Entertainment", false, money(500)),
            new Transaction(LocalDate.of(2026, 11, 25),
                    "Bus Pass", "Travel", false, money(800))
        );
        return all.subList(0, Math.max(0, Math.min(limit, all.size())));
    }

    private static BigDecimal money(long rupees) {
        return BigDecimal.valueOf(rupees);
    }
}
