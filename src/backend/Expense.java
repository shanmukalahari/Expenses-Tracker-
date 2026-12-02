package backend;

import java.time.LocalDate;

public class Expense extends Transaction {

    public Expense(int id, double amount,
                   String category, LocalDate date,
                   String description) {

        super(id, amount, category, date, description);
    }

    @Override
    public String getType() {
        return "Expense";
    }
}
