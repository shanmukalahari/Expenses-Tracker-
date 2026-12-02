
// package gui;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import javax.swing.table.TableRowSorter;
// import javax.swing.RowFilter;
// import java.awt.*;
// import javax.swing.event.DocumentEvent;
// import javax.swing.event.DocumentListener;

// public class TransactionHistory extends JFrame {

//     // Theme colours
//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(245, 248, 246);
//     Color darkText = new Color(40, 50, 45);

//     JTextField searchField;
//     JComboBox<String> filterBox;

//     JTable table;
//     DefaultTableModel model;

//     TableRowSorter<DefaultTableModel> sorter;

//     public TransactionHistory() {

//         setTitle("SpendWise - Transaction History");
//         setSize(1000, 650);
//         setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // MAIN PANEL
//         JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
//         mainPanel.setBackground(background);

//         mainPanel.setBorder(
//             BorderFactory.createEmptyBorder(30, 35, 30, 35)
//         );

//         // HEADING
//         JLabel heading = new JLabel("Transaction History");
//         heading.setFont(new Font("Arial", Font.BOLD, 28));
//         heading.setForeground(darkGreen);

//         JLabel subtitle = new JLabel(
//             "View and manage all your transactions."
//         );

//         subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
//         subtitle.setForeground(darkText);

//         JPanel headingPanel = new JPanel();
//         headingPanel.setLayout(
//             new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
//         );
//         headingPanel.setBackground(background);

//         headingPanel.add(heading);
//         headingPanel.add(Box.createVerticalStrut(8));
//         headingPanel.add(subtitle);

//         mainPanel.add(headingPanel, BorderLayout.NORTH);

//         // SEARCH AND FILTER PANEL
//         JPanel searchPanel = new JPanel(
//             new FlowLayout(FlowLayout.LEFT, 15, 10)
//         );

//         searchPanel.setBackground(background);

//         JLabel searchLabel = new JLabel("Search:");
//         searchLabel.setFont(new Font("Arial", Font.BOLD, 14));

//         searchField = new JTextField(22);
//         searchField.setPreferredSize(new Dimension(220, 35));

//         JLabel filterLabel = new JLabel("Filter by Type:");
//         filterLabel.setFont(new Font("Arial", Font.BOLD, 14));

//         filterBox = new JComboBox<>(
//             new String[]{"All", "Income", "Expense"}
//         );

//         filterBox.setPreferredSize(new Dimension(150, 35));

//         searchPanel.add(searchLabel);
//         searchPanel.add(searchField);
//         searchPanel.add(filterLabel);
//         searchPanel.add(filterBox);

//         // TABLE COLUMNS
//         String[] columns = {
//             "Date",
//             "Description",
//             "Category",
//             "Type",
//             "Amount",
//             "Payment Method"
//         };

//         // SAMPLE TRANSACTION DATA
//         Object[][] data = {

//             {"28-11-2026", "Groceries", "Food",
//              "Expense", "₹1,500", "UPI"},

//             {"27-11-2026", "Monthly Salary", "Salary",
//              "Income", "₹25,000", "Bank Transfer"},

//             {"26-11-2026", "Movie Tickets", "Entertainment",
//              "Expense", "₹500", "Debit Card"},

//             {"25-11-2026", "Bus Pass", "Travel",
//              "Expense", "₹800", "Cash"},

//             {"24-11-2026", "Freelance Work", "Income",
//              "Income", "₹5,000", "UPI"},

//             {"23-11-2026", "Shopping", "Shopping",
//              "Expense", "₹2,000", "Credit Card"}
//         };

//         model = new DefaultTableModel(data, columns) {

//             @Override
//             public boolean isCellEditable(int row, int column) {
//                 return false;
//             }
//         };

//         table = new JTable(model);

//         table.setRowHeight(40);
//         table.setFont(new Font("Arial", Font.PLAIN, 14));

//         table.setSelectionBackground(
//             new Color(220, 240, 228)
//         );

//         table.setSelectionForeground(darkText);

//         table.getTableHeader().setFont(
//             new Font("Arial", Font.BOLD, 14)
//         );

//         table.getTableHeader().setBackground(darkGreen);
//         table.getTableHeader().setForeground(Color.WHITE);

//         table.setGridColor(new Color(220, 225, 220));

//         // SEARCH AND FILTER FUNCTIONALITY
//         sorter = new TableRowSorter<>(model);
//         table.setRowSorter(sorter);

//         searchField.getDocument().addDocumentListener(
//             new DocumentListener() {

//                 public void insertUpdate(DocumentEvent e) {
//                     applyFilters();
//                 }

//                 public void removeUpdate(DocumentEvent e) {
//                     applyFilters();
//                 }

//                 public void changedUpdate(DocumentEvent e) {
//                     applyFilters();
//                 }
//             }
//         );

//         filterBox.addActionListener(e -> applyFilters());

//         // TABLE PANEL
//         JScrollPane scrollPane = new JScrollPane(table);

//         scrollPane.setBorder(
//             BorderFactory.createLineBorder(
//                 new Color(215, 220, 215)
//             )
//         );

//         // CENTER PANEL
//         JPanel centerPanel = new JPanel(new BorderLayout(10, 15));
//         centerPanel.setBackground(background);

//         centerPanel.add(searchPanel, BorderLayout.NORTH);
//         centerPanel.add(scrollPane, BorderLayout.CENTER);

//         mainPanel.add(centerPanel, BorderLayout.CENTER);

//         // CLOSE BUTTON
//         JButton closeButton = new JButton("Close");

//         closeButton.setBackground(darkGreen);
//         closeButton.setForeground(Color.WHITE);
//         closeButton.setFont(new Font("Arial", Font.BOLD, 14));

//         closeButton.setFocusPainted(false);
//         closeButton.setBorderPainted(false);

//         closeButton.setPreferredSize(
//             new Dimension(120, 40)
//         );

//         closeButton.addActionListener(e -> dispose());

//         JPanel bottomPanel = new JPanel(
//             new FlowLayout(FlowLayout.RIGHT)
//         );

//         bottomPanel.setBackground(background);
//         bottomPanel.add(closeButton);

//         mainPanel.add(bottomPanel, BorderLayout.SOUTH);

//         add(mainPanel);

//         setVisible(true);
//     }

//     // SEARCH AND FILTER METHOD
//     private void applyFilters() {

//         String searchText =
//             searchField.getText().trim().toLowerCase();

//         String selectedType =
//             filterBox.getSelectedItem().toString();

//         sorter.setRowFilter(
//             new RowFilter<DefaultTableModel, Integer>() {

//                 @Override
//                 public boolean include(
//                     Entry<? extends DefaultTableModel,
//                     ? extends Integer> entry
//                 ) {

//                     boolean matchesSearch = false;

//                     // Search through all columns
//                     for (int i = 0;
//                          i < entry.getValueCount(); i++) {

//                         String value =
//                             entry.getStringValue(i).toLowerCase();

//                         if (value.contains(searchText)) {
//                             matchesSearch = true;
//                             break;
//                         }
//                     }

//                     // Check transaction type
//                     String type = entry.getStringValue(3);

//                     boolean matchesType =
//                         selectedType.equals("All")
//                         || type.equals(selectedType);

//                     return matchesSearch && matchesType;
//                 }
//             }
//         );
//     }

//     // MAIN METHOD
//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() -> {
//             new TransactionHistory();
//         });
//     }
// }

package gui;

import backend.Transaction;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;

public class TransactionHistory extends JFrame {

    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final int COL_ID = 0;
    private static final int COL_TYPE = 4;

    // Theme colours
    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;
    Color darkText = UITheme.TEXT;

    JTextField searchField;
    JComboBox<String> filterBox;

    JTable table;
    DefaultTableModel model;

    TableRowSorter<DefaultTableModel> sorter;

    public TransactionHistory() {

        setTitle("SpendWise - Transaction History");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(background);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        // HEADING
        JLabel heading = new JLabel("Transaction History");
        heading.setFont(UITheme.font(Font.BOLD, 28));
        heading.setForeground(darkGreen);

        JLabel subtitle = new JLabel("View and manage all your transactions.");
        subtitle.setFont(UITheme.font(Font.PLAIN, 15));
        subtitle.setForeground(darkText);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(background);
        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);

        // SEARCH AND FILTER PANEL
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        searchPanel.setBackground(background);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(UITheme.font(Font.BOLD, 14));

        searchField = new RoundedTextField(22);
        searchField.setPreferredSize(new Dimension(240, 38));

        JLabel filterLabel = new JLabel("Filter by Type:");
        filterLabel.setFont(UITheme.font(Font.BOLD, 14));

        filterBox = new JComboBox<>(new String[]{"All", "Income", "Expense"});
        filterBox.setPreferredSize(new Dimension(150, 38));
        UITheme.styleComboBox(filterBox);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(filterLabel);
        searchPanel.add(filterBox);

        // TABLE (filled from the shared backend)
        String[] columns = {"ID", "Date", "Description", "Category", "Type", "Amount", "Payment Method"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        UITheme.styleTable(table);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { applyFilters(); }
            public void removeUpdate(DocumentEvent e) { applyFilters(); }
            public void changedUpdate(DocumentEvent e) { applyFilters(); }
        });
        filterBox.addActionListener(e -> applyFilters());

        JScrollPane scrollPane = UITheme.wrapTable(table);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 15));
        centerPanel.setBackground(background);
        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // BUTTONS
        JButton editButton = new RoundedButton("Edit Selected");
        JButton deleteButton = new RoundedButton("Delete Selected");
        JButton closeButton = new RoundedButton("Close");

        styleButton(editButton, lightGreen, 150);
        styleButton(deleteButton, UITheme.DANGER, 160);
        styleButton(closeButton, darkGreen, 120);

        editButton.addActionListener(e -> editSelected());
        deleteButton.addActionListener(e -> deleteSelected());
        closeButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        bottomPanel.setBackground(background);
        bottomPanel.add(editButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(closeButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Load data, and reload whenever something changes elsewhere
        loadRows();
        Runnable listener = this::loadRows;
        app.AppContext.addChangeListener(listener);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                app.AppContext.removeChangeListener(listener);
            }
        });

        setVisible(true);
    }

    private void styleButton(JButton button, Color color, int width) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(UITheme.font(Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(width, 40));
    }

    // FILL THE TABLE FROM THE BACKEND (newest first)
    private void loadRows() {
        List<Transaction> all = app.AppContext.transactions.getAllTransactions();
        all.sort(Comparator.comparing(Transaction::getDate, Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparing(Transaction::getId, Comparator.reverseOrder()));

        model.setRowCount(0);
        for (Transaction t : all) {
            model.addRow(new Object[]{
                t.getId(),
                t.getDate().format(DATE),
                t.getDescription(),
                t.getCategory(),
                t.getType(),
                (t.getType().equalsIgnoreCase("Income") ? "+" : "-")
                    + UITheme.formatMoney(BigDecimal.valueOf(t.getAmount())),
                app.AppContext.storage.getMode(t.getId())
            });
        }
    }

    private Transaction selectedTransaction() {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a transaction first.");
            return null;
        }
        int id = (Integer) model.getValueAt(table.convertRowIndexToModel(viewRow), COL_ID);
        return app.AppContext.transactions.findTransactionById(id);
    }

    // DELETE
    private void deleteSelected() {
        Transaction t = selectedTransaction();
        if (t == null) return;

        int answer = JOptionPane.showConfirmDialog(this,
            "Delete \"" + t.getDescription() + "\" (" + UITheme.formatMoney(BigDecimal.valueOf(t.getAmount())) + ")?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) return;

        app.AppContext.transactions.deleteTransaction(t.getId());
        app.AppContext.storage.forget(t.getId());
        persistAndNotify();
    }

    // EDIT
    private void editSelected() {
        Transaction t = selectedTransaction();
        if (t == null) return;

        JTextField description = new JTextField(t.getDescription(), 18);
        JTextField amount = new JTextField(String.valueOf(t.getAmount()), 18);
        JTextField category = new JTextField(t.getCategory(), 18);
        JTextField date = new JTextField(t.getDate().format(DATE), 18);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 12));
        form.add(new JLabel("Description:")); form.add(description);
        form.add(new JLabel("Amount (\u20B9):")); form.add(amount);
        form.add(new JLabel("Category:")); form.add(category);
        form.add(new JLabel("Date (DD-MM-YYYY):")); form.add(date);

        if (JOptionPane.showConfirmDialog(this, form, "Edit " + t.getType(),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;

        try {
            double newAmount = Double.parseDouble(amount.getText().trim());
            if (!Double.isFinite(newAmount) || newAmount <= 0) throw new NumberFormatException();
            LocalDate newDate = LocalDate.parse(date.getText().trim(), DATE);
            String newCategory = category.getText().trim();
            String newDescription = description.getText().trim();
            if (newCategory.isEmpty() || newDescription.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Description and category cannot be empty.");
                return;
            }
            app.AppContext.transactions.editTransaction(t.getId(), newAmount, newCategory, newDate, newDescription);
            persistAndNotify();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid positive amount.",
                "Invalid Amount", JOptionPane.ERROR_MESSAGE);
        } catch (java.time.format.DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid date in DD-MM-YYYY format.",
                "Invalid Date", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void persistAndNotify() {
        try {
            app.AppContext.storage.saveAll(app.AppContext.transactions);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Changed in this session, but could not save to CSV: " + ex.getMessage(),
                "CSV Save Error", JOptionPane.ERROR_MESSAGE);
        }
        app.AppContext.fireChanged();
    }

    // SEARCH AND FILTER METHOD
    private void applyFilters() {

        String searchText = searchField.getText().trim().toLowerCase();
        String selectedType = filterBox.getSelectedItem().toString();

        sorter.setRowFilter(new RowFilter<DefaultTableModel, Integer>() {
            @Override
            public boolean include(Entry<? extends DefaultTableModel, ? extends Integer> entry) {

                boolean matchesSearch = false;
                for (int i = 0; i < entry.getValueCount(); i++) {
                    if (entry.getStringValue(i).toLowerCase().contains(searchText)) {
                        matchesSearch = true;
                        break;
                    }
                }

                boolean matchesType = selectedType.equals("All")
                    || entry.getStringValue(COL_TYPE).equals(selectedType);

                return matchesSearch && matchesType;
            }
        });
    }

    // MAIN METHOD
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TransactionHistory());
    }
}
