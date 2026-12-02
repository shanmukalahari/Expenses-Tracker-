package data;

import java.math.BigDecimal;
import java.time.LocalDate;

/** One income or expense entry. The amount is always positive. */
public class Transaction {

    private final LocalDate date;
    private final String description;
    private final String category;
    private final boolean income;
    private final BigDecimal amount;

    public Transaction(LocalDate date, String description, String category,
            boolean income, BigDecimal amount) {
        this.date = date;
        this.description = description;
        this.category = category;
        this.income = income;
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public boolean isIncome() {
        return income;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
