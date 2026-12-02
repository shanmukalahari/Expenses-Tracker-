package backend;

public class SpendingInsights {

    private AnalyticsManager analytics;

    // Constructor
    public SpendingInsights(AnalyticsManager analytics) {
        this.analytics = analytics;
    }

    // Generate smart spending insights
    public void generateInsights() {

        double income = analytics.getTotalIncome();
        double expenses = analytics.getTotalExpenses();
        double balance = analytics.getBalance();
        double savings = analytics.getSavingsPercentage();

        System.out.println("\n===== SMART SPENDING INSIGHTS =====");

        // Highest spending category
        System.out.println("Highest Spending Category: "
            + analytics.getHighestSpendingCategory());

        // Income and expense analysis
        if (income == 0) {
            System.out.println("No income recorded yet.");
        } else if (expenses > income) {
            System.out.println(
                "Warning: Your expenses are higher than your income!"
            );
        } else {
            System.out.println(
                "Your expenses are within your recorded income."
            );
        }

        // Savings analysis
        System.out.println("Your Savings Percentage: "
            + String.format("%.2f", savings) + "%");

        if (income > 0 && savings < 20) {
            System.out.println(
                "Suggestion: Try reducing unnecessary expenses."
            );
        } else if (income > 0 && savings >= 20) {
            System.out.println(
                "Good job! You are maintaining positive savings."
            );
        }

        // Balance analysis
        System.out.println("Available Balance: " + balance);

        if (balance < 0) {
            System.out.println(
                "Suggestion: Review your expenses to improve your balance."
            );
        } else {
            System.out.println(
                "Keep tracking your income and expenses regularly!"
            );
        }
    }
}
