
// package gui;

// import javax.swing.*;
// import javax.swing.table.DefaultTableModel;
// import java.awt.*;

// public class Dashboard extends JFrame {

//     // Theme colours
//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(245, 248, 246);
//     Color darkText = new Color(40, 50, 45);

//     public Dashboard() {

//         setTitle("SpendWise - Dashboard");
//         setSize(1000, 650);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // MAIN PANEL
//         JPanel mainPanel = new JPanel(new BorderLayout());
//         mainPanel.setBackground(background);

//         // LEFT SIDEBAR
//         JPanel sidebar = new JPanel();
//         sidebar.setBackground(darkGreen);
//         sidebar.setPreferredSize(new Dimension(250, 700));
//         sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

//         // JLabel logo = new JLabel("SpendWise");
//         // logo.setFont(new Font("Arial", Font.BOLD, 27));
//         // logo.setForeground(Color.WHITE);
//         // logo.setBorder(BorderFactory.createEmptyBorder(30, 20, 40, 10));

//         // sidebar.add(logo);
//         JLabel logo = new JLabel("SpendWise");
//         logo.setFont(new Font("Arial", Font.BOLD, 27));
//         logo.setForeground(Color.WHITE);
        
//         logo.setHorizontalAlignment(SwingConstants.CENTER);
//         logo.setAlignmentX(Component.CENTER_ALIGNMENT);
//         logo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
//         logo.setBorder(
//             BorderFactory.createEmptyBorder(30, 0, 40, 0)
//         );
        
//         sidebar.add(logo);


//         String[] menuItems = {
//             "Dashboard",
//             "Transactions",
//             "Add Expense",
//             "Budget",
//             "Analytics"
//         };

//         for (String item : menuItems) {

//             JButton button = new JButton(item);

//             button.setMaximumSize(new Dimension(220, 50));
//             button.setAlignmentX(Component.CENTER_ALIGNMENT);
//             button.setBackground(darkGreen);
//             button.setForeground(Color.WHITE);
//             button.setFont(new Font("Arial", Font.PLAIN, 16));
//             button.setBorderPainted(false);
//             button.setFocusPainted(false);
//             button.setHorizontalAlignment(SwingConstants.LEFT);

//             if (item.equals("Dashboard")) {
//                 button.setBackground(lightGreen);
//                 button.setFont(
//                     new Font("Arial", Font.BOLD, 16)
//                 );
//             }

//             if (item.equals("Add Expense")) {
//                 button.addActionListener(e -> {
//                     new AddTransactionFrame();
//                 });
//             }
//             if (item.equals("Transactions")) {
//                 button.addActionListener(e -> {
//                     new TransactionHistory();
//                 });
//             }
//             if (item.equals("Budget")) {
//                 button.addActionListener(e -> {
//                     new Budget();
//                 });
//             }
//             if (item.equals("Analytics")) {
//                 button.addActionListener(e -> {
//                     new Analytics();
//                 });
//             }

//             sidebar.add(button);
//             sidebar.add(Box.createVerticalStrut(10));
//         }

//         // MAIN CONTENT
//         JPanel contentPanel = new JPanel(new BorderLayout(20, 20));
//         contentPanel.setBackground(background);
//         contentPanel.setBorder(
//             BorderFactory.createEmptyBorder(30, 30, 30, 30)
//         );

//         // TOP SECTION
//         JPanel topPanel = new JPanel(new BorderLayout());
//         topPanel.setBackground(background);

//         JLabel welcome = new JLabel("Welcome to SpendWise!");
//         welcome.setFont(new Font("Arial", Font.BOLD, 28));
//         welcome.setForeground(darkText);

//         JLabel subtitle = new JLabel(
//             "Here's an overview of your finances."
//         );
//         subtitle.setFont(new Font("Arial", Font.PLAIN, 15));

//         JPanel headingPanel = new JPanel();
//         headingPanel.setBackground(background);
//         headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));

//         headingPanel.add(welcome);
//         headingPanel.add(Box.createVerticalStrut(8));
//         headingPanel.add(subtitle);

//         topPanel.add(headingPanel, BorderLayout.WEST);

//         // SUMMARY CARDS
//         JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
//         cardsPanel.setBackground(background);

//         cardsPanel.add(createCard(
//             "Total Balance", "₹25,000", new Color(230, 244, 235)
//         ));

//         cardsPanel.add(createCard(
//             "Total Income", "₹35,000", new Color(230, 244, 235)
//         ));

//         cardsPanel.add(createCard(
//             "Total Expenses", "₹10,000", new Color(250, 235, 235)
//         ));

//         // QUICK ACTIONS
//         JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
//         actionsPanel.setBackground(background);

//         JButton addIncome = new JButton("+ Add Income");
//         JButton addExpense = new JButton("+ Add Expense");



//         addIncome.setBackground(lightGreen);
//         addExpense.setBackground(darkGreen);

//         addIncome.setForeground(Color.WHITE);
//         addExpense.setForeground(Color.WHITE);

//         addIncome.setFocusPainted(false);
//         addExpense.setFocusPainted(false);
//         addIncome.setBorderPainted(false);
//         addExpense.setBorderPainted(false);
//         addIncome.setOpaque(true);
//         addExpense.setOpaque(true);

//         addIncome.addActionListener(e -> {
//             new AddTransactionFrame();
        
//         });
//         // OPEN ADD TRANSACTION SCREEN
//         addExpense.addActionListener(e -> {
//             new AddTransactionFrame();
//         });

//         actionsPanel.add(addIncome);
//         actionsPanel.add(addExpense);

//         // RECENT TRANSACTIONS
//         JLabel recentLabel = new JLabel("Recent Transactions");
//         recentLabel.setFont(new Font("Arial", Font.BOLD, 20));
//         recentLabel.setForeground(darkText);

//         String[] columns = {
//             "Date", "Description", "Category", "Amount"
//         };

//         Object[][] data = {
//             {"28 Nov", "Groceries", "Food", "-₹1,500"},
//             {"27 Nov", "Salary", "Income", "+₹25,000"},
//             {"26 Nov", "Movie", "Entertainment", "-₹500"},
//             {"25 Nov", "Bus Pass", "Travel", "-₹800"}
//         };

//         DefaultTableModel model =
//             new DefaultTableModel(data, columns) {
//                 @Override
//                 public boolean isCellEditable(int row, int column) {
//                     return false;
//                 }
//             };

//         JTable table = new JTable(model);
//         table.setRowHeight(35);
//         table.setFont(new Font("Arial", Font.PLAIN, 14));
//         table.getTableHeader().setFont(
//             new Font("Arial", Font.BOLD, 14)
//         );

//         JScrollPane scrollPane = new JScrollPane(table);

//         // LOWER SECTION
//         JPanel lowerPanel = new JPanel(new BorderLayout(10, 10));
//         lowerPanel.setBackground(background);

//         lowerPanel.add(recentLabel, BorderLayout.NORTH);
//         lowerPanel.add(scrollPane, BorderLayout.CENTER);

//         // COMBINE CONTENT
//         JPanel centerPanel = new JPanel();
//         centerPanel.setBackground(background);
//         centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

//         centerPanel.add(cardsPanel);
//         centerPanel.add(Box.createVerticalStrut(20));
//         centerPanel.add(actionsPanel);
//         centerPanel.add(Box.createVerticalStrut(15));
//         centerPanel.add(lowerPanel);

//         contentPanel.add(topPanel, BorderLayout.NORTH);
//         contentPanel.add(centerPanel, BorderLayout.CENTER);

//         // ADD EVERYTHING
//         mainPanel.add(sidebar, BorderLayout.WEST);
//         mainPanel.add(contentPanel, BorderLayout.CENTER);

//         add(mainPanel);

//         setVisible(true);
//     }

//     // METHOD TO CREATE SUMMARY CARDS
//     private JPanel createCard(
//         String title, String amount, Color cardColor
//     ) {

//         JPanel card = new JPanel();
//         card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
//         card.setBackground(cardColor);

//         card.setBorder(
//             BorderFactory.createEmptyBorder(20, 15, 20, 15)
//         );

//         JLabel titleLabel = new JLabel(title);
//         titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));

//         JLabel amountLabel = new JLabel(amount);
//         amountLabel.setFont(new Font("Arial", Font.BOLD, 25));
//         amountLabel.setForeground(darkGreen);

//         card.add(titleLabel);
//         card.add(Box.createVerticalStrut(15));
//         card.add(amountLabel);

//         return card;
//     }
// }
package gui;

import data.DashboardData;
import data.Transaction;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class Dashboard extends JFrame {

    // Theme colours
    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;
    Color darkText = UITheme.TEXT;

    // Where the displayed values come from
    private final DashboardData dashboardData;
    private JPanel mainPanel;
    private JScrollPane contentScroll;

    public Dashboard() {
        this(app.AppContext.dashboardData);
    }

    public Dashboard(DashboardData dashboardData) {

        this.dashboardData = dashboardData;

        setTitle("SpendWise - Dashboard");
        // Use a large window, but never bigger than the screen
        Rectangle screen = GraphicsEnvironment
            .getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setSize(Math.min(1280, screen.width), Math.min(860, screen.height));
        setMinimumSize(new Dimension(
            Math.min(1080, screen.width), Math.min(650, screen.height)
        ));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(background);

        // LEFT SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(UITheme.PRIMARY_DARK);
        sidebar.setPreferredSize(new Dimension(230, 650));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(0, 14, 20, 14));

        JLabel logo = new JLabel("SpendWise");
        logo.setFont(UITheme.font(Font.BOLD, 27));
        logo.setForeground(Color.WHITE);

        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        logo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        logo.setBorder(
            BorderFactory.createEmptyBorder(30, 0, 36, 0)
        );

        sidebar.add(logo);


        String[] menuItems = {
            "Dashboard",
            "Transactions",
            "Add Expense",
            "Budget",
            "Analytics"
        };

        for (String item : menuItems) {

            JButton button = new NavButton(item, item.equals("Dashboard"));

            button.setPreferredSize(new Dimension(202, 46));
            button.setMaximumSize(new Dimension(202, 46));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);

            if (item.equals("Add Expense")) {
                button.addActionListener(e -> {
                    new AddTransactionFrame();
                });
            }
            if (item.equals("Transactions")) {
                button.addActionListener(e -> {
                    new TransactionHistory();
                });
            }
            if (item.equals("Budget")) {
                button.addActionListener(e -> {
                    new Budget();
                });
            }
            if (item.equals("Analytics")) {
                button.addActionListener(e -> {
                    new Analytics();
                });
            }

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(8));
        }

        contentScroll = buildContent();

        // ADD EVERYTHING
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentScroll, BorderLayout.CENTER);

        add(mainPanel);

        // Keep the numbers up to date while this window is open
        Runnable listener = this::refresh;
        app.AppContext.addChangeListener(listener);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                app.AppContext.removeChangeListener(listener);
            }
        });

        setVisible(true);
    }

    // BUILDS THE RIGHT-HAND SIDE (cards, charts, budget, recent transactions)
    private JScrollPane buildContent() {

        // MAIN CONTENT
        JPanel contentPanel = new ScrollablePanel(new BorderLayout(0, 14));
        contentPanel.setBackground(background);
        contentPanel.setBorder(
            BorderFactory.createEmptyBorder(18, 22, 16, 22)
        );

        // TOP SECTION
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 4));

        JLabel welcome = new JLabel("Welcome to SpendWise!");
        welcome.setFont(UITheme.font(Font.BOLD, 28));
        welcome.setForeground(darkText);

        JLabel subtitle = new JLabel(
            "Here's an overview of your finances."
        );
        subtitle.setFont(UITheme.font(Font.PLAIN, 15));
        subtitle.setForeground(UITheme.MUTED);

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));

        headingPanel.add(welcome);
        headingPanel.add(Box.createVerticalStrut(4));
        headingPanel.add(subtitle);

        topPanel.add(headingPanel, BorderLayout.WEST);

        // SUMMARY CARDS
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        cardsPanel.setOpaque(false);

        cardsPanel.add(createCard(
            "Total Balance",
            UITheme.formatMoney(dashboardData.getTotalBalance()),
            darkGreen
        ));

        cardsPanel.add(createCard(
            "Total Income",
            UITheme.formatMoney(dashboardData.getTotalIncome()),
            UITheme.TEAL
        ));

        cardsPanel.add(createCard(
            "Total Expenses",
            UITheme.formatMoney(dashboardData.getTotalExpenses()),
            UITheme.DANGER
        ));

        // QUICK ACTIONS
        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        actionsPanel.setOpaque(false);

        JButton addIncome = new RoundedButton("+ Add Income");
        JButton addExpense = new RoundedButton("+ Add Expense");

        addIncome.setBackground(UITheme.TEAL.darker());
        addExpense.setBackground(darkGreen);

        addIncome.addActionListener(e -> new AddTransactionFrame("Income"));
        addExpense.addActionListener(e -> new AddTransactionFrame("Expense"));

        actionsPanel.add(addIncome);
        actionsPanel.add(addExpense);
        topPanel.add(actionsPanel, BorderLayout.EAST);

        // CHARTS
        JPanel chartsPanel = new JPanel(new GridBagLayout());
        chartsPanel.setOpaque(false);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weighty = 1;
        c.weightx = 0.56;
        c.insets = new Insets(0, 0, 0, 10);
        chartsPanel.add(createSection(
            "Monthly Spending Overview",
            new MonthlyBarChart(dashboardData.getSpendingByMonth())
        ), c);

        c.weightx = 0.44;
        c.insets = new Insets(0, 0, 0, 0);
        chartsPanel.add(createSection(
            "Expenses by Category",
            new DonutChart(dashboardData.getSpendingByCategory())
        ), c);

        // RECENT TRANSACTIONS
        String[] columns = {
            "Date", "Description", "Category", "Amount (\u20B9)"
        };

        Object[][] data = createTableData(
            dashboardData.getRecentTransactions(5)
        );

        DefaultTableModel model =
            new DefaultTableModel(data, columns) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        JTable table = new JTable(model);
        UITheme.styleTable(table);

        JScrollPane scrollPane = UITheme.wrapTable(table);
        // Tall enough to show every recent row (header + rows + border)
        scrollPane.setPreferredSize(new Dimension(
            400, 42 + Math.max(2, model.getRowCount()) * table.getRowHeight()
        ));

        // LOWER SECTION
        JPanel lowerPanel = createSection("Recent Transactions", scrollPane);

        // COMBINE CONTENT
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);

        GridBagConstraints row = new GridBagConstraints();
        row.gridx = 0;
        row.weightx = 1;
        row.fill = GridBagConstraints.HORIZONTAL;
        row.anchor = GridBagConstraints.NORTH;
        row.insets = new Insets(0, 0, 10, 0);

        centerPanel.add(cardsPanel, row);
        centerPanel.add(chartsPanel, row);
        centerPanel.add(createBudgetPanel(), row);

        row.weighty = 1;
        row.insets = new Insets(0, 0, 0, 0);
        centerPanel.add(lowerPanel, row);

        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(centerPanel, BorderLayout.CENTER);

        // Scrolls on small screens
        JScrollPane scroll = new JScrollPane(contentPanel);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(
            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        return scroll;
    }

    // REDRAWS THE DASHBOARD AFTER DATA CHANGES (transaction added/edited/deleted, budget set)
    private void refresh() {
        mainPanel.remove(contentScroll);
        contentScroll = buildContent();
        mainPanel.add(contentScroll, BorderLayout.CENTER);
        mainPanel.revalidate();
        mainPanel.repaint();
    }


    // METHOD TO CREATE SUMMARY CARDS
    private JPanel createCard(
        String title, String amount, Color cardColor
    ) {

        // The primary card is filled green; the others are white with an accent
        boolean filled = cardColor.equals(UITheme.PRIMARY);

        JPanel card = new RoundedPanel(null, 16);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(filled ? cardColor : UITheme.CARD);

        JLabel titleLabel = new JLabel("\u25CF  " + title);
        titleLabel.setFont(UITheme.font(Font.PLAIN, 14));
        titleLabel.setForeground(filled ? UITheme.MINT : cardColor);

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(UITheme.font(Font.BOLD, 28));
        amountLabel.setForeground(filled ? Color.WHITE : darkText);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(amountLabel);

        return card;
    }

    // WHITE CARD WITH A TITLE
    private JPanel createSection(String title, JComponent body) {

        JPanel section = new RoundedPanel(new BorderLayout(0, 10), 14);

        JLabel label = new JLabel(title);
        label.setFont(UITheme.font(Font.BOLD, 17));
        label.setForeground(darkText);

        section.add(label, BorderLayout.NORTH);
        section.add(body, BorderLayout.CENTER);

        return section;
    }

    // BUDGET UTILISATION
    private JPanel createBudgetPanel() {

        BigDecimal budget = dashboardData.getMonthlyBudget();
        BigDecimal spent = dashboardData.getMonthlySpent();

        int percent = 0;
        String message = "No budget has been set for this month.";

        if (budget.signum() > 0) {
            percent = spent.multiply(BigDecimal.valueOf(100))
                .divide(budget, 0, RoundingMode.HALF_UP)
                .intValue();

            BigDecimal remaining = budget.subtract(spent);

            message = UITheme.formatMoney(spent) + " of "
                + UITheme.formatMoney(budget) + " used  \u2022  "
                + UITheme.formatMoney(remaining.abs())
                + (remaining.signum() >= 0 ? " remaining" : " over budget");
        }

        JPanel body = new JPanel(new BorderLayout(0, 8));
        body.setOpaque(false);

        JLabel details = new JLabel(message);
        details.setFont(UITheme.font(Font.PLAIN, 13));
        details.setForeground(UITheme.MUTED);

        JLabel percentLabel = new JLabel(percent + "%");
        percentLabel.setFont(UITheme.font(Font.BOLD, 15));
        percentLabel.setForeground(
            percent >= 100 ? UITheme.DANGER : darkGreen
        );

        JPanel textRow = new JPanel(new BorderLayout());
        textRow.setOpaque(false);
        textRow.add(details, BorderLayout.WEST);
        textRow.add(percentLabel, BorderLayout.EAST);

        body.add(textRow, BorderLayout.NORTH);
        body.add(new BudgetProgressBar(percent), BorderLayout.CENTER);

        return createSection("Budget Utilisation", body);
    }

    // CONVERT TRANSACTIONS INTO TABLE ROWS
    private Object[][] createTableData(List<Transaction> transactions) {

        DateTimeFormatter format =
            DateTimeFormatter.ofPattern("dd MMM", Locale.ENGLISH);

        Object[][] rows = new Object[transactions.size()][];

        for (int i = 0; i < rows.length; i++) {
            Transaction t = transactions.get(i);
            rows[i] = new Object[]{
                t.getDate().format(format),
                t.getDescription(),
                t.getCategory(),
                (t.isIncome() ? "+" : "-")
                    + UITheme.formatMoney(t.getAmount())
            };
        }
        return rows;
    }

    // A panel that fills the width of the scroll pane
    private static class ScrollablePanel extends JPanel implements Scrollable {

        ScrollablePanel(LayoutManager layout) {
            super(layout);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle r, int o, int d) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle r, int o, int d) {
            return r.height;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return getParent().getHeight() > getPreferredSize().height;
        }
    }
}
