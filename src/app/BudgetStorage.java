package app;

import backend.BudgetManager;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Saves category budgets to budgets.csv (Category,Limit). */
public final class BudgetStorage {
    private final Path file;

    public BudgetStorage(Path file) { this.file = file; }

    public void loadInto(BudgetManager budgets) throws IOException {
        if (!Files.exists(file)) return;
        try (BufferedReader r = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line = r.readLine(); // header
            while ((line = r.readLine()) != null) {
                int comma = line.lastIndexOf(',');
                if (comma < 0) continue;
                try {
                    String category = line.substring(0, comma).replace("\"", "").trim();
                    budgets.setBudget(category, Double.parseDouble(line.substring(comma + 1).trim()));
                } catch (RuntimeException ignored) { }
            }
        }
    }

    public void save(BudgetManager budgets) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("Category,Limit");
        for (Map.Entry<String, Double> e : budgets.getBudgets().entrySet())
            lines.add("\"" + e.getKey().replace("\"", "") + "\"," + e.getValue());
        Files.write(file, lines, StandardCharsets.UTF_8);
    }
}
