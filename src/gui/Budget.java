
// package gui;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class Budget extends JFrame {

//     // Theme colours
//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(245, 248, 246);
//     Color darkText = new Color(40, 50, 45);

//     JLabel totalBudgetLabel;
//     DefaultTableModel model;
//     JTable table;

//     public Budget() {

//         setTitle("SpendWise - Budget Management");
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
//         JLabel heading = new JLabel("Budget Management");
//         heading.setFont(new Font("Arial", Font.BOLD, 28));
//         heading.setForeground(darkGreen);

//         JLabel subtitle = new JLabel(
//             "Set your spending limits and manage your money wisely."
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

//         // CENTER PANEL
//         JPanel centerPanel = new JPanel(new BorderLayout(15, 20));
//         centerPanel.setBackground(background);

//         // TOTAL BUDGET CARD
//         JPanel summaryPanel = new JPanel(new BorderLayout());
//         summaryPanel.setBackground(new Color(230, 244, 235));

//         summaryPanel.setBorder(
//             BorderFactory.createEmptyBorder(20, 25, 20, 25)
//         );

//         JLabel summaryTitle = new JLabel("Total Allocated Budget");
//         summaryTitle.setFont(new Font("Arial", Font.PLAIN, 16));
//         summaryTitle.setForeground(darkText);

//         totalBudgetLabel = new JLabel("₹25,000");
//         totalBudgetLabel.setFont(
//             new Font("Arial", Font.BOLD, 30)
//         );
//         totalBudgetLabel.setForeground(darkGreen);

//         JPanel summaryContent = new JPanel();
//         summaryContent.setBackground(new Color(230, 244, 235));
//         summaryContent.setLayout(
//             new BoxLayout(summaryContent, BoxLayout.Y_AXIS)
//         );

//         summaryContent.add(summaryTitle);
//         summaryContent.add(Box.createVerticalStrut(10));
//         summaryContent.add(totalBudgetLabel);

//         summaryPanel.add(summaryContent, BorderLayout.WEST);

//         centerPanel.add(summaryPanel, BorderLayout.NORTH);

//         // TABLE COLUMNS
//         String[] columns = {
//             "Category",
//             "Budget Limit",
//             "Amount Spent",
//             "Remaining",
//             "Status"
//         };

//         // SAMPLE DATA
//         Object[][] data = {

//             {"Food", "₹5,000", "₹3,000", "₹2,000",
//              "Within Budget"},

//             {"Travel", "₹3,000", "₹2,500", "₹500",
//              "Within Budget"},

//             {"Shopping", "₹7,000", "₹8,000", "-₹1,000",
//              "Over Budget"},

//             {"Entertainment", "₹4,000", "₹1,500", "₹2,500",
//              "Within Budget"},

//             {"Bills", "₹6,000", "₹5,000", "₹1,000",
//              "Within Budget"}
//         };

//         model = new DefaultTableModel(data, columns) {

//             @Override
//             public boolean isCellEditable(int row, int column) {
//                 return false;
//             }
//         };

//         table = new JTable(model);

//         table.setRowHeight(45);
//         table.setFont(new Font("Arial", Font.PLAIN, 14));

//         table.getTableHeader().setFont(
//             new Font("Arial", Font.BOLD, 14)
//         );

//         table.getTableHeader().setBackground(darkGreen);
//         table.getTableHeader().setForeground(Color.WHITE);

//         table.setGridColor(new Color(220, 225, 220));

//         JScrollPane scrollPane = new JScrollPane(table);

//         centerPanel.add(scrollPane, BorderLayout.CENTER);

//         mainPanel.add(centerPanel, BorderLayout.CENTER);

//         // BOTTOM BUTTONS
//         JPanel bottomPanel = new JPanel(
//             new FlowLayout(FlowLayout.RIGHT, 15, 5)
//         );

//         bottomPanel.setBackground(background);

//         JButton addBudgetButton = new JButton("+ Add Budget");
//         JButton closeButton = new JButton("Close");

//         styleButton(addBudgetButton, lightGreen);
//         styleButton(closeButton, darkGreen);

//         bottomPanel.add(addBudgetButton);
//         bottomPanel.add(closeButton);

//         mainPanel.add(bottomPanel, BorderLayout.SOUTH);

//         // BUTTON ACTIONS
//         addBudgetButton.addActionListener(e -> addBudget());

//         closeButton.addActionListener(e -> dispose());

//         add(mainPanel);

//         setVisible(true);
//     }

//     // BUTTON STYLING
//     private void styleButton(JButton button, Color color) {

//         button.setBackground(color);
//         button.setForeground(Color.WHITE);

//         button.setFont(
//             new Font("Arial", Font.BOLD, 14)
//         );

//         button.setFocusPainted(false);
//         button.setBorderPainted(false);
//         button.setOpaque(true);

//         button.setPreferredSize(
//             new Dimension(150, 40)
//         );
//     }

//     // ADD BUDGET METHOD
//     private void addBudget() {

//         JComboBox<String> categoryBox = new JComboBox<>(
//             new String[]{
//                 "Food",
//                 "Travel",
//                 "Shopping",
//                 "Entertainment",
//                 "Bills",
//                 "Health",
//                 "Education",
//                 "Other"
//             }
//         );

//         JTextField amountField = new JTextField(15);

//         JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));

//         formPanel.add(new JLabel("Category:"));
//         formPanel.add(categoryBox);

//         formPanel.add(new JLabel("Budget Limit (₹):"));
//         formPanel.add(amountField);

//         int result = JOptionPane.showConfirmDialog(
//             this,
//             formPanel,
//             "Add New Budget",
//             JOptionPane.OK_CANCEL_OPTION,
//             JOptionPane.PLAIN_MESSAGE
//         );

//         if (result != JOptionPane.OK_OPTION) {
//             return;
//         }

//         String category =
//             categoryBox.getSelectedItem().toString();

//         String amountText = amountField.getText().trim();

//         if (amountText.isEmpty()) {

//             JOptionPane.showMessageDialog(
//                 this,
//                 "Please enter a budget amount."
//             );

//             return;
//         }

//         try {

//             double budgetAmount = Double.parseDouble(amountText);

//             if (!Double.isFinite(budgetAmount)
//                     || budgetAmount <= 0) {
//                 throw new NumberFormatException();
//             }

//             // Add new budget to table
//             model.addRow(new Object[]{
//                 category,
//                 "₹" + budgetAmount,
//                 "₹0.00",
//                 "₹" + budgetAmount,
//                 "Within Budget"
//             });

//             updateTotalBudget();

//             JOptionPane.showMessageDialog(
//                 this,
//                 "Budget added successfully!"
//             );

//         } catch (NumberFormatException ex) {

//             JOptionPane.showMessageDialog(
//                 this,
//                 "Please enter a valid positive amount.",
//                 "Invalid Amount",
//                 JOptionPane.ERROR_MESSAGE
//             );
//         }
//     }

//     // UPDATE TOTAL BUDGET
//     private void updateTotalBudget() {

//         double total = 0;

//         for (int i = 0; i < model.getRowCount(); i++) {

//             String amount =
//                 model.getValueAt(i, 1).toString();

//             amount = amount.replace("₹", "").replace(",", "");

//             total += Double.parseDouble(amount);
//         }

//         totalBudgetLabel.setText(
//             "₹" + String.format("%.2f", total)
//         );
//     }

//     // MAIN METHOD
//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() -> {
//             new Budget();
//         });
//     }
// }

package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

public class Budget extends JFrame {

    // Theme colours
    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;
    Color darkText = UITheme.TEXT;

    JLabel totalBudgetLabel;
    DefaultTableModel model;
    JTable table;

    public Budget() {

        setTitle("SpendWise - Budget Management");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(background);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // HEADING
        JLabel heading = new JLabel("Budget Management");
        heading.setFont(UITheme.font(Font.BOLD, 28));
        heading.setForeground(darkGreen);

        JLabel subtitle = new JLabel(
            "Set your spending limits and manage your money wisely."
        );

        subtitle.setFont(UITheme.font(Font.PLAIN, 15));
        subtitle.setForeground(darkText);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );
        headingPanel.setBackground(background);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(subtitle);

        mainPanel.add(headingPanel, BorderLayout.NORTH);

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new BorderLayout(15, 20));
        centerPanel.setBackground(background);

        // TOTAL BUDGET CARD
        JPanel summaryPanel = new RoundedPanel(new BorderLayout(), 20);
        summaryPanel.setBackground(UITheme.MINT_SOFT);

        JLabel summaryTitle = new JLabel("Total Allocated Budget");
        summaryTitle.setFont(UITheme.font(Font.PLAIN, 16));
        summaryTitle.setForeground(darkText);

        totalBudgetLabel = new JLabel("");
        totalBudgetLabel.setFont(
            UITheme.font(Font.BOLD, 30)
        );
        totalBudgetLabel.setForeground(darkGreen);

        JPanel summaryContent = new JPanel();
        summaryContent.setOpaque(false);
        summaryContent.setLayout(
            new BoxLayout(summaryContent, BoxLayout.Y_AXIS)
        );

        summaryContent.add(summaryTitle);
        summaryContent.add(Box.createVerticalStrut(10));
        summaryContent.add(totalBudgetLabel);

        summaryPanel.add(summaryContent, BorderLayout.WEST);

        centerPanel.add(summaryPanel, BorderLayout.NORTH);

        // TABLE COLUMNS
        String[] columns = {
            "Category",
            "Budget Limit",
            "Amount Spent",
            "Remaining",
            "Status"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(45);
        UITheme.styleTable(table);

        JScrollPane scrollPane = UITheme.wrapTable(table);

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // BOTTOM BUTTONS
        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 15, 5)
        );

        bottomPanel.setBackground(background);

        JButton addBudgetButton = new RoundedButton("+ Add Budget");
        JButton removeBudgetButton = new RoundedButton("Remove Selected");
        JButton closeButton = new RoundedButton("Close");

        styleButton(addBudgetButton, lightGreen);
        styleButton(removeBudgetButton, UITheme.DANGER);
        styleButton(closeButton, darkGreen);

        bottomPanel.add(addBudgetButton);
        bottomPanel.add(removeBudgetButton);
        bottomPanel.add(closeButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS
        addBudgetButton.addActionListener(e -> addBudget());
        removeBudgetButton.addActionListener(e -> removeBudget());

        closeButton.addActionListener(e -> dispose());

        add(mainPanel);

        // Fill from the backend, and refresh when transactions/budgets change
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

    private static String money(double v) {
        return UITheme.formatMoney(BigDecimal.valueOf(v));
    }

    // FILL THE TABLE: limit, spent THIS MONTH, remaining, status
    private void loadRows() {
        model.setRowCount(0);
        for (Map.Entry<String, Double> e : app.AppContext.budgets.getBudgets().entrySet()) {
            double limit = e.getValue();
            double spent = app.AppContext.budgets.getSpentThisMonth(app.AppContext.transactions, e.getKey());
            double remaining = limit - spent;
            String status = spent > limit ? "Over Budget"
                          : spent >= 0.8 * limit ? "Near Limit"
                          : "Within Budget";
            model.addRow(new Object[]{e.getKey(), money(limit), money(spent), money(remaining), status});
        }
        totalBudgetLabel.setText(money(app.AppContext.budgets.getTotalBudget()));
    }

    // REMOVE SELECTED BUDGET
    private void removeBudget() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a budget first.");
            return;
        }
        String category = model.getValueAt(row, 0).toString();
        app.AppContext.budgets.removeBudget(category);
        saveAndNotify();
    }

    private void saveAndNotify() {
        try {
            app.AppContext.budgetStorage.save(app.AppContext.budgets);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save budgets.csv: " + ex.getMessage(),
                "Save Error", JOptionPane.ERROR_MESSAGE);
        }
        app.AppContext.fireChanged();
    }

    // BUTTON STYLING
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);

        button.setFont(
            UITheme.font(Font.BOLD, 14)
        );

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(
            new Dimension(150, 40)
        );
    }

    // ADD BUDGET METHOD
    private void addBudget() {

        JComboBox<String> categoryBox = new JComboBox<>(
            app.AppContext.categories(
                "Food", "Travel", "Shopping", "Entertainment", "Bills",
                "Health", "Education", "Other"
            )
        );

        JTextField amountField = new JTextField(15);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryBox);

        formPanel.add(new JLabel("Budget Limit (₹):"));
        formPanel.add(amountField);

        int result = JOptionPane.showConfirmDialog(
            this,
            formPanel,
            "Add New Budget",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String category =
            categoryBox.getSelectedItem().toString();

        String amountText = amountField.getText().trim();

        if (amountText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a budget amount."
            );

            return;
        }

        try {

            double budgetAmount = Double.parseDouble(amountText);

            if (!Double.isFinite(budgetAmount)
                    || budgetAmount <= 0) {
                throw new NumberFormatException();
            }

            // Saves (or replaces) the budget for this category
            app.AppContext.budgets.setBudget(category, budgetAmount);
            saveAndNotify();

            JOptionPane.showMessageDialog(
                this,
                "Budget added successfully!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid positive amount.",
                "Invalid Amount",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Budget();
        });
    }
}
