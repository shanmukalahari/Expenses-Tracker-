package backend;

import java.time.LocalDate;

public abstract class Transaction {

    protected int id;
    protected double amount;
    protected String category;
    protected LocalDate date;
    protected String description;

    // Constructor
    public Transaction(int id, double amount,
                       String category, LocalDate date,
                       String description) {

        this.id = id;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    // Setter methods

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Abstract method
    public abstract String getType();
}
