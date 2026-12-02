package data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Everything the dashboard needs to display. The dashboard only knows about
 * this interface, so a database class can replace the sample class later.
 */
public interface DashboardData {

    BigDecimal getTotalBalance();

    BigDecimal getTotalIncome();

    BigDecimal getTotalExpenses();

    /** Budget limit for the current month. */
    BigDecimal getMonthlyBudget();

    /** Amount spent against that budget in the current month. */
    BigDecimal getMonthlySpent();

    /** Month name to amount, oldest first (use a LinkedHashMap). */
    Map<String, BigDecimal> getSpendingByMonth();

    /** Category name to amount spent. */
    Map<String, BigDecimal> getSpendingByCategory();

    /** Newest first, at most "limit" items. */
    List<Transaction> getRecentTransactions(int limit);
}
