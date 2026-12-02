package app;

import backend.Expense;
import backend.Income;
import backend.Transaction;
import backend.TransactionManager;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Reads/writes transactions.csv.
 * Columns: S.No, Date, Mode, Category, Amount, Income/Expense, Currency, Description
 * (the teammate's file has the first seven; Description is an optional eighth column).
 */
public final class CsvStorage {
    static final String HEADER = "S.No,Date,Mode,Category,Amount,Income/Expense,Currency,Description";
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private final Path file;
    private int nextId = 1;
    private final List<String> preservedTransferRows = new ArrayList<>();
    private final Map<Integer, String> modes = new HashMap<>();

    public CsvStorage() { this(Paths.get("transactions.csv")); }
    public CsvStorage(Path file) { this.file = file; }

    public Path getFile() { return file; }

    public void loadInto(TransactionManager manager) throws IOException {
        if (!Files.exists(file)) {
            Path parent = file.toAbsolutePath().getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.write(file, Collections.singletonList(HEADER), StandardCharsets.UTF_8);
            return;
        }
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line = reader.readLine(); // header
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                List<String> c = parse(line);
                if (c.size() < 7) continue;
                int id;
                try { id = Integer.parseInt(c.get(0).trim()); } catch (NumberFormatException ex) { continue; }
                nextId = Math.max(nextId, id + 1);
                String type = c.get(5).trim();
                if (type.equalsIgnoreCase("Transfer-Out")) { preservedTransferRows.add(line); continue; }
                try {
                    LocalDate date = LocalDate.parse(c.get(1).trim(), DATE);
                    double amount = Double.parseDouble(c.get(4).trim());
                    if (amount <= 0 || !Double.isFinite(amount)) continue;
                    String mode = c.get(2).trim();
                    String category = c.get(3).trim();
                    String description = c.size() > 7 ? c.get(7).trim() : "";
                    if (description.isEmpty()) description = category; // old rows had no description
                    Transaction t;
                    if (type.equalsIgnoreCase("Income")) t = new Income(id, amount, category, date, description);
                    else if (type.equalsIgnoreCase("Expense")) t = new Expense(id, amount, category, date, description);
                    else continue;
                    manager.addTransaction(t);
                    modes.put(id, mode);
                } catch (RuntimeException ignored) { /* skip malformed rows without stopping startup */ }
            }
        }
    }

    public synchronized void append(Transaction t, String mode) throws IOException {
        modes.put(t.getId(), mode);
        boolean newFile = !Files.exists(file);
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        boolean needsNewline = !newFile && !endsWithNewline();
        try (BufferedWriter w = Files.newBufferedWriter(file, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            if (newFile) w.write(HEADER + "\n");
            if (needsNewline) w.write("\n");
            w.write(row(t, mode) + "\n");
        }
    }

    /** Rewrites the whole file (used after an edit or delete). */
    public synchronized void saveAll(TransactionManager manager) throws IOException {
        List<Transaction> all = manager.getAllTransactions();
        all.sort(Comparator.comparingInt(Transaction::getId));
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        Path tmp = file.resolveSibling(file.getFileName() + ".tmp");
        try (BufferedWriter w = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
            w.write(HEADER + "\n");
            for (Transaction t : all) w.write(row(t, modes.getOrDefault(t.getId(), "Cash")) + "\n");
            for (String transfer : preservedTransferRows) w.write(transfer + "\n");
        }
        try { Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
        catch (AtomicMoveNotSupportedException e) { Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING); }
    }

    public String getMode(int id) { return modes.getOrDefault(id, ""); }
    public void setMode(int id, String mode) { modes.put(id, mode); }
    public void forget(int id) { modes.remove(id); }

    public synchronized int nextId() { return nextId++; }

    private boolean endsWithNewline() throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(file.toFile(), "r")) {
            if (raf.length() == 0) return true;
            raf.seek(raf.length() - 1);
            int b = raf.read();
            return b == '\n' || b == '\r';
        }
    }

    private static String row(Transaction t, String mode) {
        return csv(String.valueOf(t.getId())) + "," + csv(t.getDate().format(DATE)) + ","
                + csv(mode) + "," + csv(t.getCategory()) + "," + amount(t.getAmount()) + ","
                + csv(t.getType()) + ",INR," + csv(t.getDescription());
    }

    private static String amount(double a) {
        return a == Math.rint(a) ? String.valueOf((long) a) : String.valueOf(a);
    }

    private static String csv(String s) { return "\"" + (s == null ? "" : s.replace("\"", "\"\"")) + "\""; }

    private static List<String> parse(String line) {
        List<String> out = new ArrayList<>(); StringBuilder b = new StringBuilder(); boolean q = false;
        for (int i = 0; i < line.length(); i++) { char ch = line.charAt(i);
            if (ch == '"') { if (q && i + 1 < line.length() && line.charAt(i + 1) == '"') { b.append('"'); i++; } else q = !q; }
            else if (ch == ',' && !q) { out.add(b.toString()); b.setLength(0); } else b.append(ch);
        } out.add(b.toString()); return out;
    }
}
