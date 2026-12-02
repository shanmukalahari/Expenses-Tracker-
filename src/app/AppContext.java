package app;

import backend.AnalyticsManager;
import backend.BudgetManager;
import backend.TransactionManager;
import data.BackendDashboardData;
import data.DashboardData;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** One shared in-memory backend and CSV store for the whole desktop app. */
public final class AppContext {

    private static final List<Runnable> listeners = new CopyOnWriteArrayList<>();

    public static final TransactionManager transactions = new TransactionManager();
    public static final AnalyticsManager analytics = new AnalyticsManager(transactions);
    public static final BudgetManager budgets = new BudgetManager();
    public static final CsvStorage storage = new CsvStorage(locate("transactions.csv"));
    public static final BudgetStorage budgetStorage = new BudgetStorage(locate("budgets.csv"));
    public static final DashboardData dashboardData = new BackendDashboardData(transactions, analytics, budgets);

    static {
        try { storage.loadInto(transactions); }
        catch (IOException e) { System.err.println("Could not load transactions.csv: " + e.getMessage()); }
        try { budgetStorage.loadInto(budgets); }
        catch (IOException e) { System.err.println("Could not load budgets.csv: " + e.getMessage()); }
        System.out.println("SpendWise data file: " + storage.getFile().toAbsolutePath()
                + "  (" + transactions.getAllTransactions().size() + " transactions loaded)");
    }

    private AppContext() { }

    /** Default category names plus every category already present in the data (for drop-downs). */
    public static String[] categories(String... defaults) {
        java.util.Set<String> set = new java.util.LinkedHashSet<>(java.util.Arrays.asList(defaults));
        java.util.Set<String> extra = new java.util.TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (backend.Transaction t : transactions.getAllTransactions()) {
            String c = t.getCategory();
            boolean known = false;
            for (String d : set) if (d.equalsIgnoreCase(c)) { known = true; break; }
            if (!known) extra.add(c);
        }
        set.addAll(extra);
        return set.toArray(new String[0]);
    }

    /** Screens register here to be told when data changes, so they can redraw. */
    public static void addChangeListener(Runnable r) { listeners.add(r); }
    public static void removeChangeListener(Runnable r) { listeners.remove(r); }
    public static void fireChanged() { for (Runnable r : listeners) r.run(); }

    /**
     * Finds a data file regardless of where the program was started from:
     * the current folder first, then its parent (e.g. when started inside out/ or src/).
     */
    private static Path locate(String name) {
        Path here = Paths.get(System.getProperty("user.dir"), name);
        if (Files.exists(here)) return here;
        Path parent = Paths.get(System.getProperty("user.dir")).getParent();
        if (parent != null && Files.exists(parent.resolve(name))) return parent.resolve(name);
        return here;
    }
}
