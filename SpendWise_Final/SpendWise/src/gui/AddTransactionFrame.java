
// package gui;

// import javax.swing.*;
// import java.awt.*;
// import java.time.LocalDate;
// import java.time.format.DateTimeFormatter;

// public class AddTransactionFrame extends JFrame {

//     // Theme colours
//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(245, 248, 246);
//     Color darkText = new Color(40, 50, 45);

//     // Form components
//     JTextField descriptionField;
//     JTextField amountField;
//     JTextField dateField;

//     JComboBox<String> typeBox;
//     JComboBox<String> categoryBox;
//     JComboBox<String> paymentBox;

//     // Remember the initially selected transaction type
//     private String initialType;

//     // Default constructor
//     public AddTransactionFrame() {
//         this("Expense");
//     }

//     // Constructor with transaction type
//     public AddTransactionFrame(String transactionType) {

//         initialType = transactionType;

//         setTitle("SpendWise - Add Transaction");
//         setSize(1000, 650);
//         setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // MAIN PANEL
//         JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
//         mainPanel.setBackground(background);
//         mainPanel.setBorder(
//             BorderFactory.createEmptyBorder(30, 40, 30, 40)
//         );

//         // HEADING
//         JLabel heading = new JLabel("Add Transaction");
//         heading.setFont(new Font("Arial", Font.BOLD, 28));
//         heading.setForeground(darkGreen);

//         JLabel subtitle = new JLabel(
//             "Enter your income or expense details below."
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

//         // FORM PANEL
//         JPanel formPanel = new JPanel(new GridLayout(6, 2, 15, 20));
//         formPanel.setBackground(Color.WHITE);
//         formPanel.setBorder(
//             BorderFactory.createEmptyBorder(30, 30, 30, 30)
//         );

//         // Transaction Type
//         typeBox = new JComboBox<>(
//             new String[]{"Expense", "Income"}
//         );

//         typeBox.setSelectedItem(initialType);

//         // Description
//         descriptionField = new JTextField();

//         // Amount
//         amountField = new JTextField();

//         // Category
//         categoryBox = new JComboBox<>(
//             new String[]{
//                 "Food",
//                 "Travel",
//                 "Shopping",
//                 "Entertainment",
//                 "Bills",
//                 "Health",
//                 "Education",
//                 "Salary",
//                 "Other"
//             }
//         );

//         // Date
//         dateField = new JTextField(
//             LocalDate.now().format(
//                 DateTimeFormatter.ofPattern("dd-MM-yyyy")
//             )
//         );

//         // Payment Method
//         paymentBox = new JComboBox<>(
//             new String[]{
//                 "Cash",
//                 "UPI",
//                 "Debit Card",
//                 "Credit Card",
//                 "Bank Transfer"
//             }
//         );

//         // Add components to form
//         addFormRow(formPanel, "Transaction Type", typeBox);
//         addFormRow(formPanel, "Description", descriptionField);
//         addFormRow(formPanel, "Amount (₹)", amountField);
//         addFormRow(formPanel, "Category", categoryBox);
//         addFormRow(formPanel, "Date (DD-MM-YYYY)", dateField);
//         addFormRow(formPanel, "Payment Method", paymentBox);

//         mainPanel.add(formPanel, BorderLayout.CENTER);

//         // BUTTONS
//         JPanel buttonPanel = new JPanel(
//             new FlowLayout(FlowLayout.RIGHT, 15, 5)
//         );

//         buttonPanel.setBackground(background);

//         JButton clearButton = new JButton("Clear");
//         JButton saveButton = new JButton("Save Transaction");
//         JButton closeButton = new JButton("Close");

//         styleButton(clearButton, darkGreen);
//         styleButton(saveButton, lightGreen);
//         styleButton(closeButton, darkGreen);

//         // BUTTON ACTIONS
//         clearButton.addActionListener(e -> clearForm());
//         saveButton.addActionListener(e -> saveTransaction());
//         closeButton.addActionListener(e -> dispose());

//         buttonPanel.add(clearButton);
//         buttonPanel.add(saveButton);
//         buttonPanel.add(closeButton);

//         mainPanel.add(buttonPanel, BorderLayout.SOUTH);

//         add(mainPanel);

//         setVisible(true);
//     }

//     // METHOD TO ADD FORM ROWS
//     private void addFormRow(
//         JPanel panel,
//         String labelText,
//         JComponent component
//     ) {

//         JLabel label = new JLabel(labelText);
//         label.setFont(new Font("Arial", Font.BOLD, 14));
//         label.setForeground(darkText);

//         component.setFont(new Font("Arial", Font.PLAIN, 14));

//         panel.add(label);
//         panel.add(component);
//     }

//     // METHOD TO STYLE BUTTONS
//     private void styleButton(JButton button, Color color) {

//         button.setBackground(color);
//         button.setForeground(Color.WHITE);
//         button.setFont(new Font("Arial", Font.BOLD, 14));

//         button.setFocusPainted(false);
//         button.setBorderPainted(false);
//         button.setOpaque(true);

//         button.setPreferredSize(new Dimension(180, 40));
//     }

//     // SAVE TRANSACTION METHOD
//     private void saveTransaction() {

//         String type = typeBox.getSelectedItem().toString();
//         String description = descriptionField.getText().trim();
//         String amountText = amountField.getText().trim();
//         String category = categoryBox.getSelectedItem().toString();
//         String date = dateField.getText().trim();
//         String payment = paymentBox.getSelectedItem().toString();

//         // Check empty fields
//         if (description.isEmpty() || amountText.isEmpty()
//                 || date.isEmpty()) {

//             JOptionPane.showMessageDialog(
//                 this,
//                 "Please fill in all the fields.",
//                 "Missing Information",
//                 JOptionPane.WARNING_MESSAGE
//             );

//             return;
//         }

//         // Validate amount
//         double amount;

//         try {
//             amount = Double.parseDouble(amountText);

//             if (!Double.isFinite(amount) || amount <= 0) {
//                 throw new NumberFormatException();
//             }

//         } catch (NumberFormatException ex) {

//             JOptionPane.showMessageDialog(
//                 this,
//                 "Please enter a valid positive amount.",
//                 "Invalid Amount",
//                 JOptionPane.ERROR_MESSAGE
//             );

//             return;
//         }

//         // Validate date
//         try {
//             LocalDate.parse(
//                 date,
//                 DateTimeFormatter.ofPattern("dd-MM-yyyy")
//             );

//         } catch (Exception ex) {

//             JOptionPane.showMessageDialog(
//                 this,
//                 "Please enter a valid date in DD-MM-YYYY format.",
//                 "Invalid Date",
//                 JOptionPane.ERROR_MESSAGE
//             );

//             return;
//         }

//         // Display success message
//         JOptionPane.showMessageDialog(
//             this,
//             "Transaction added successfully!\n\n"
//             + "Type: " + type + "\n"
//             + "Description: " + description + "\n"
//             + "Amount: ₹" + amount + "\n"
//             + "Category: " + category + "\n"
//             + "Date: " + date + "\n"
//             + "Payment Method: " + payment,
//             "Success",
//             JOptionPane.INFORMATION_MESSAGE
//         );
//     }

//     // CLEAR FORM METHOD
//     private void clearForm() {

//         descriptionField.setText("");
//         amountField.setText("");

//         dateField.setText(
//             LocalDate.now().format(
//                 DateTimeFormatter.ofPattern("dd-MM-yyyy")
//             )
//         );

//         // Restore the original transaction type
//         typeBox.setSelectedItem(initialType);

//         categoryBox.setSelectedIndex(0);
//         paymentBox.setSelectedIndex(0);
//     }

//     // MAIN METHOD
//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() -> {
//             new AddTransactionFrame();
//         });
//     }
// }
package gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AddTransactionFrame extends JFrame {

    // Theme colours
    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;
    Color darkText = UITheme.TEXT;

    // Form components
    JTextField descriptionField;
    JTextField amountField;
    JTextField dateField;

    JComboBox<String> typeBox;
    JComboBox<String> categoryBox;
    JComboBox<String> paymentBox;

    public AddTransactionFrame() {
        this("Expense");
    }

    /** @param defaultType "Income" or "Expense" - which type is pre-selected */
    public AddTransactionFrame(String defaultType) {

        setTitle("SpendWise - Add Transaction");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(background);
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );

        // HEADING
        JLabel heading = new JLabel("Add Transaction");
        heading.setFont(UITheme.font(Font.BOLD, 28));
        heading.setForeground(darkGreen);

        JLabel subtitle = new JLabel(
            "Enter your income or expense details below."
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

        // FORM PANEL
        JPanel formPanel = new RoundedPanel(new GridLayout(6, 2, 15, 18), 28);

        // Transaction Type
        typeBox = new JComboBox<>(
            new String[]{"Expense", "Income"}
        );

        // Description
        descriptionField = new RoundedTextField(20);

        // Amount
        amountField = new RoundedTextField(20);

        // Category
        categoryBox = new JComboBox<>(
            app.AppContext.categories(
                "Food", "Travel", "Shopping", "Entertainment", "Bills",
                "Health", "Education", "Salary", "Other"
            )
        );

        // Date
        dateField = new RoundedTextField(20);
        dateField.setText(
            LocalDate.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
            )
        );

        // Payment Method
        paymentBox = new JComboBox<>(
            new String[]{
                "Cash",
                "UPI",
                "Debit Card",
                "Credit Card",
                "Bank Transfer"
            }
        );

        typeBox.setSelectedItem(defaultType);

        UITheme.styleComboBox(typeBox);
        UITheme.styleComboBox(categoryBox);
        UITheme.styleComboBox(paymentBox);

        // Add components to form
        addFormRow(formPanel, "Transaction Type", typeBox);
        addFormRow(formPanel, "Description", descriptionField);
        addFormRow(formPanel, "Amount (₹)", amountField);
        addFormRow(formPanel, "Category", categoryBox);
        addFormRow(formPanel, "Date (DD-MM-YYYY)", dateField);
        addFormRow(formPanel, "Payment Method", paymentBox);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // BUTTONS
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 15, 5)
        );
        buttonPanel.setBackground(background);

        JButton clearButton = new RoundedButton("Clear");
        JButton saveButton = new RoundedButton("Save Transaction");
        JButton closeButton = new RoundedButton("Close");

        styleButton(clearButton, darkGreen);
        styleButton(saveButton, lightGreen);
        styleButton(closeButton, darkGreen);

        clearButton.addActionListener(e -> clearForm());
        saveButton.addActionListener(e -> saveTransaction());
        closeButton.addActionListener(e -> dispose());

        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(closeButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    // METHOD TO ADD FORM ROWS
    private void addFormRow(
        JPanel panel,
        String labelText,
        JComponent component
    ) {

        JLabel label = new JLabel(labelText);
        label.setFont(UITheme.font(Font.BOLD, 14));
        label.setForeground(darkText);

        component.setFont(UITheme.font(Font.PLAIN, 14));

        panel.add(label);
        panel.add(component);
    }

    // METHOD TO STYLE BUTTONS
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(UITheme.font(Font.BOLD, 14));

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(new Dimension(180, 40));
    }

    // SAVE TRANSACTION METHOD
    private void saveTransaction() {

        String type = typeBox.getSelectedItem().toString();
        String description = descriptionField.getText().trim();
        String amountText = amountField.getText().trim();
        String category = categoryBox.getSelectedItem().toString();
        String date = dateField.getText().trim();
        String payment = paymentBox.getSelectedItem().toString();

        // Check empty fields
        if (description.isEmpty() || amountText.isEmpty()
                || date.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all the fields.",
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Validate amount
        double amount;

        try {
            amount = Double.parseDouble(amountText);

            if (!Double.isFinite(amount) || amount <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid positive amount.",
                "Invalid Amount",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Validate date
        try {
            LocalDate.parse(
                date,
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid date in DD-MM-YYYY format.",
                "Invalid Date",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Save the transaction in the shared backend and append it to CSV.
        try {
            LocalDate parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            int id = app.AppContext.storage.nextId();
            backend.Transaction transaction = type.equalsIgnoreCase("Income")
                ? new backend.Income(id, amount, category, parsedDate, description)
                : new backend.Expense(id, amount, category, parsedDate, description);
            app.AppContext.transactions.addTransaction(transaction);
            app.AppContext.storage.append(transaction, payment);
        } catch (java.io.IOException ex) {
            app.AppContext.fireChanged();
            JOptionPane.showMessageDialog(this,
                "Transaction was added in this session, but could not be saved to CSV: " + ex.getMessage(),
                "CSV Save Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Tell the open Dashboard / History / Analytics / Budget windows to redraw
        app.AppContext.fireChanged();

        // Display success message
        JOptionPane.showMessageDialog(
            this,
            "Transaction added successfully!\n\n"
            + "Type: " + type + "\n"
            + "Description: " + description + "\n"
            + "Amount: ₹" + amount + "\n"
            + "Category: " + category + "\n"
            + "Date: " + date + "\n"
            + "Payment Method: " + payment,
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );

        clearForm();
    }

    // CLEAR FORM METHOD
    private void clearForm() {

        descriptionField.setText("");
        amountField.setText("");

        dateField.setText(
            LocalDate.now().format(
                DateTimeFormatter.ofPattern("dd-MM-yyyy")
            )
        );

        typeBox.setSelectedIndex(0);
        categoryBox.setSelectedIndex(0);
        paymentBox.setSelectedIndex(0);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AddTransactionFrame();
        });
    }
}
