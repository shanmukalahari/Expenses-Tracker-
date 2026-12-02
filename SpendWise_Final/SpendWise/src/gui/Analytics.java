
// package gui;

// import javax.swing.*;
// import java.awt.*;
// import java.awt.geom.Arc2D;

// public class Analytics extends JFrame {

//     // Theme colours
//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(245, 248, 246);
//     Color darkText = new Color(40, 50, 45);

//     // Sample financial data
//     double totalIncome = 45000;
//     double totalExpenses = 18000;
//     double totalSavings = totalIncome - totalExpenses;

//     String[] categories = {
//         "Food", "Travel", "Shopping",
//         "Entertainment", "Bills"
//     };

//     double[] expenses = {
//         4000, 2500, 5000, 2000, 4500
//     };

//     public Analytics() {

//         setTitle("SpendWise - Analytics");
//         setSize(1000, 650);
//         setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
//         setLocationRelativeTo(null);

//         // MAIN PANEL
//         JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
//         mainPanel.setBackground(background);

//         mainPanel.setBorder(
//             BorderFactory.createEmptyBorder(25, 30, 25, 30)
//         );

//         // HEADING
//         JLabel heading = new JLabel("Financial Analytics");
//         heading.setFont(new Font("Arial", Font.BOLD, 28));
//         heading.setForeground(darkGreen);

//         JLabel subtitle = new JLabel(
//             "Understand your income, expenses and savings."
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

//         // CENTER CONTENT
//         JPanel centerPanel = new JPanel(new BorderLayout(15, 20));
//         centerPanel.setBackground(background);

//         // SUMMARY CARDS
//         JPanel cardsPanel = new JPanel(
//             new GridLayout(1, 3, 15, 15)
//         );
//         cardsPanel.setBackground(background);

//         cardsPanel.add(createCard(
//             "Total Income",
//             "₹" + String.format("%.2f", totalIncome),
//             new Color(230, 244, 235)
//         ));

//         cardsPanel.add(createCard(
//             "Total Expenses",
//             "₹" + String.format("%.2f", totalExpenses),
//             new Color(250, 235, 235)
//         ));

//         cardsPanel.add(createCard(
//             "Net Savings",
//             "₹" + String.format("%.2f", totalSavings),
//             new Color(235, 240, 250)
//         ));

//         centerPanel.add(cardsPanel, BorderLayout.NORTH);

//         // CHARTS PANEL
//         JPanel chartsPanel = new JPanel(
//             new GridLayout(1, 2, 20, 20)
//         );
//         chartsPanel.setBackground(background);

//         // INCOME VS EXPENSES CHART
//         JPanel incomeExpensePanel = createChartContainer(
//             "Income vs Expenses"
//         );

//         incomeExpensePanel.add(
//             new BarChartPanel(totalIncome, totalExpenses),
//             BorderLayout.CENTER
//         );

//         // CATEGORY-WISE EXPENSE CHART
//         JPanel categoryPanel = createChartContainer(
//             "Category-wise Expenses"
//         );

//         categoryPanel.add(
//             new PieChartPanel(categories, expenses),
//             BorderLayout.CENTER
//         );

//         chartsPanel.add(incomeExpensePanel);
//         chartsPanel.add(categoryPanel);

//         centerPanel.add(chartsPanel, BorderLayout.CENTER);

//         // MONTHLY SUMMARY
//         JPanel summaryPanel = new JPanel(new BorderLayout());
//         summaryPanel.setBackground(new Color(230, 244, 235));

//         summaryPanel.setBorder(
//             BorderFactory.createEmptyBorder(15, 20, 15, 20)
//         );

//         JLabel summaryLabel = new JLabel(
//             "Monthly Summary: You saved ₹"
//             + String.format("%.2f", totalSavings)
//             + " this month."
//         );

//         summaryLabel.setFont(
//             new Font("Arial", Font.BOLD, 15)
//         );

//         summaryLabel.setForeground(darkGreen);

//         summaryPanel.add(summaryLabel, BorderLayout.CENTER);

//         centerPanel.add(summaryPanel, BorderLayout.SOUTH);

//         mainPanel.add(centerPanel, BorderLayout.CENTER);

//         // CLOSE BUTTON
//         JButton closeButton = new JButton("Close");

//         closeButton.setBackground(darkGreen);
//         closeButton.setForeground(Color.WHITE);
//         closeButton.setFont(new Font("Arial", Font.BOLD, 14));
//         closeButton.setFocusPainted(false);
//         closeButton.setBorderPainted(false);
//         closeButton.setPreferredSize(new Dimension(120, 38));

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

//     // CREATE SUMMARY CARD
//     private JPanel createCard(
//         String title,
//         String amount,
//         Color cardColor
//     ) {

//         JPanel card = new JPanel();
//         card.setLayout(
//             new BoxLayout(card, BoxLayout.Y_AXIS)
//         );

//         card.setBackground(cardColor);

//         card.setBorder(
//             BorderFactory.createEmptyBorder(20, 15, 20, 15)
//         );

//         JLabel titleLabel = new JLabel(title);
//         titleLabel.setFont(new Font("Arial", Font.PLAIN, 15));

//         JLabel amountLabel = new JLabel(amount);
//         amountLabel.setFont(
//             new Font("Arial", Font.BOLD, 23)
//         );
//         amountLabel.setForeground(darkGreen);

//         card.add(titleLabel);
//         card.add(Box.createVerticalStrut(12));
//         card.add(amountLabel);

//         return card;
//     }

//     // CREATE CHART CONTAINER
//     private JPanel createChartContainer(String title) {

//         JPanel panel = new JPanel(new BorderLayout(10, 10));
//         panel.setBackground(Color.WHITE);

//         panel.setBorder(
//             BorderFactory.createCompoundBorder(
//                 BorderFactory.createLineBorder(
//                     new Color(220, 225, 220)
//                 ),
//                 BorderFactory.createEmptyBorder(15, 15, 15, 15)
//             )
//         );

//         JLabel label = new JLabel(title);
//         label.setFont(new Font("Arial", Font.BOLD, 18));
//         label.setForeground(darkGreen);

//         panel.add(label, BorderLayout.NORTH);

//         return panel;
//     }

//     // BAR CHART
//     class BarChartPanel extends JPanel {

//         double income;
//         double expense;

//         BarChartPanel(double income, double expense) {
//             this.income = income;
//             this.expense = expense;
//             setBackground(Color.WHITE);
//             setPreferredSize(new Dimension(400, 300));
//         }

//         @Override
//         protected void paintComponent(Graphics g) {

//             super.paintComponent(g);

//             Graphics2D g2 = (Graphics2D) g.create();

//             g2.setRenderingHint(
//                 RenderingHints.KEY_ANTIALIASING,
//                 RenderingHints.VALUE_ANTIALIAS_ON
//             );

//             int width = getWidth();
//             int height = getHeight();

//             int baseY = height - 55;
//             int chartTop = 35;
//             int chartHeight = baseY - chartTop;

//             double max = Math.max(income, expense) * 1.2;

//             int barWidth = 65;

//             int incomeHeight =
//                 (int) (income / max * chartHeight);

//             int expenseHeight =
//                 (int) (expense / max * chartHeight);

//             int incomeX = width / 2 - 95;
//             int expenseX = width / 2 + 30;

//             // BASE LINE
//             g2.setColor(Color.GRAY);
//             g2.drawLine(
//                 35, baseY, width - 25, baseY
//             );

//             // INCOME BAR
//             g2.setColor(lightGreen);

//             g2.fillRoundRect(
//                 incomeX,
//                 baseY - incomeHeight,
//                 barWidth,
//                 incomeHeight,
//                 12, 12
//             );

//             // EXPENSE BAR
//             g2.setColor(new Color(210, 100, 100));

//             g2.fillRoundRect(
//                 expenseX,
//                 baseY - expenseHeight,
//                 barWidth,
//                 expenseHeight,
//                 12, 12
//             );

//             // AMOUNT LABELS
//             g2.setColor(darkText);
//             g2.setFont(new Font("Arial", Font.BOLD, 12));

//             g2.drawString(
//                 "₹" + String.format("%.0f", income),
//                 incomeX - 3,
//                 baseY - incomeHeight - 10
//             );

//             g2.drawString(
//                 "₹" + String.format("%.0f", expense),
//                 expenseX - 3,
//                 baseY - expenseHeight - 10
//             );

//             // CATEGORY LABELS
//             g2.setFont(new Font("Arial", Font.PLAIN, 13));

//             g2.drawString(
//                 "Income", incomeX + 5, baseY + 22
//             );

//             g2.drawString(
//                 "Expenses", expenseX - 5, baseY + 22
//             );

//             g2.dispose();
//         }
//     }

//     // PIE CHART
//     class PieChartPanel extends JPanel {

//         String[] labels;
//         double[] values;

//         Color[] chartColors = {
//             new Color(39, 134, 94),
//             new Color(72, 140, 190),
//             new Color(235, 170, 75),
//             new Color(165, 110, 180),
//             new Color(210, 100, 100)
//         };

//         PieChartPanel(String[] labels, double[] values) {

//             this.labels = labels;
//             this.values = values;

//             setBackground(Color.WHITE);
//             setPreferredSize(new Dimension(400, 300));
//         }

//         @Override
//         protected void paintComponent(Graphics g) {

//             super.paintComponent(g);

//             Graphics2D g2 = (Graphics2D) g.create();

//             g2.setRenderingHint(
//                 RenderingHints.KEY_ANTIALIASING,
//                 RenderingHints.VALUE_ANTIALIAS_ON
//             );

//             double total = 0;

//             for (double value : values) {
//                 total += value;
//             }

//             int diameter = Math.min(
//                 180, Math.min(getWidth() - 40, getHeight() - 90)
//             );

//             diameter = Math.max(diameter, 80);

//             int x = (getWidth() - diameter) / 2;
//             int y = 10;

//             double startAngle = 90;

//             // DRAW PIE CHART
//             for (int i = 0; i < values.length; i++) {

//                 double angle = values[i] / total * 360;

//                 g2.setColor(chartColors[i % chartColors.length]);

//                 g2.fill(new Arc2D.Double(
//                     x, y, diameter, diameter,
//                     startAngle, -angle, Arc2D.PIE
//                 ));

//                 startAngle -= angle;
//             }

//             // DRAW LEGEND
//             int legendY = diameter + 30;
//             int legendX = 20;

//             g2.setFont(new Font("Arial", Font.PLAIN, 12));

//             for (int i = 0; i < labels.length; i++) {

//                 int col = i % 2;
//                 int row = i / 2;

//                 int currentX = legendX + col * 180;
//                 int currentY = legendY + row * 23;

//                 g2.setColor(chartColors[i % chartColors.length]);

//                 g2.fillRect(
//                     currentX,
//                     currentY - 10,
//                     12,
//                     12
//                 );

//                 g2.setColor(darkText);

//                 g2.drawString(
//                     labels[i],
//                     currentX + 18,
//                     currentY
//                 );
//             }

//             g2.dispose();
//         }
//     }

//     // MAIN METHOD
//     public static void main(String[] args) {

//         SwingUtilities.invokeLater(() -> {
//             new Analytics();
//         });
//     }
// }

package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;

public class Analytics extends JFrame {

    // Theme colours
    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;
    Color darkText = UITheme.TEXT;

    // Real financial data (filled by loadData() from the shared backend)
    double totalIncome;
    double totalExpenses;
    double totalSavings;
    String highestCategory;

    String[] categories = new String[0];
    double[] expenses = new double[0];

    private void loadData() {
        backend.AnalyticsManager analytics = app.AppContext.analytics;
        totalIncome = analytics.getTotalIncome();
        totalExpenses = analytics.getTotalExpenses();
        totalSavings = analytics.getBalance();
        highestCategory = analytics.getHighestSpendingCategory();

        // Largest categories first; anything past the 7th is grouped as "Others"
        java.util.List<java.util.Map.Entry<String, Double>> sorted =
            new java.util.ArrayList<>(analytics.getCategoryWiseExpenses().entrySet());
        sorted.sort((x, y) -> Double.compare(y.getValue(), x.getValue()));

        int shown = Math.min(sorted.size(), 7);
        double others = 0;
        for (int k = shown; k < sorted.size(); k++) others += sorted.get(k).getValue();

        int n = shown + (others > 0 ? 1 : 0);
        categories = new String[n];
        expenses = new double[n];
        for (int k = 0; k < shown; k++) {
            categories[k] = sorted.get(k).getKey();
            expenses[k] = sorted.get(k).getValue();
        }
        if (others > 0) {
            categories[n - 1] = "Others";
            expenses[n - 1] = others;
        }
    }

    public Analytics() {

        setTitle("SpendWise - Analytics");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        buildUI();

        // Redraw when transactions change while this window is open
        Runnable listener = () -> {
            getContentPane().removeAll();
            buildUI();
            revalidate();
            repaint();
        };
        app.AppContext.addChangeListener(listener);
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                app.AppContext.removeChangeListener(listener);
            }
        });

        setVisible(true);
    }

    private void buildUI() {

        loadData();

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(background);

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // HEADING
        JLabel heading = new JLabel("Financial Analytics");
        heading.setFont(UITheme.font(Font.BOLD, 28));
        heading.setForeground(darkGreen);

        JLabel subtitle = new JLabel(
            "Understand your income, expenses and savings."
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

        // CENTER CONTENT
        JPanel centerPanel = new JPanel(new BorderLayout(15, 20));
        centerPanel.setBackground(background);

        // SUMMARY CARDS
        JPanel cardsPanel = new JPanel(
            new GridLayout(1, 3, 15, 15)
        );
        cardsPanel.setBackground(background);

        cardsPanel.add(createCard(
            "Total Income",
            UITheme.formatMoney(java.math.BigDecimal.valueOf(totalIncome)),
            UITheme.MINT_SOFT
        ));

        cardsPanel.add(createCard(
            "Total Expenses",
            UITheme.formatMoney(java.math.BigDecimal.valueOf(totalExpenses)),
            UITheme.DANGER_SOFT
        ));

        cardsPanel.add(createCard(
            "Net Savings",
            UITheme.formatMoney(java.math.BigDecimal.valueOf(totalSavings)),
            new Color(235, 240, 250)
        ));

        centerPanel.add(cardsPanel, BorderLayout.NORTH);

        // CHARTS PANEL
        JPanel chartsPanel = new JPanel(
            new GridLayout(1, 2, 20, 20)
        );
        chartsPanel.setBackground(background);

        // INCOME VS EXPENSES CHART
        JPanel incomeExpensePanel = createChartContainer(
            "Income vs Expenses"
        );

        incomeExpensePanel.add(
            new BarChartPanel(totalIncome, totalExpenses),
            BorderLayout.CENTER
        );

        // CATEGORY-WISE EXPENSE CHART
        JPanel categoryPanel = createChartContainer(
            "Category-wise Expenses"
        );

        categoryPanel.add(
            new PieChartPanel(categories, expenses),
            BorderLayout.CENTER
        );

        chartsPanel.add(incomeExpensePanel);
        chartsPanel.add(categoryPanel);

        centerPanel.add(chartsPanel, BorderLayout.CENTER);

        // MONTHLY SUMMARY
        JPanel summaryPanel = new RoundedPanel(new BorderLayout(), 14);
        summaryPanel.setBackground(UITheme.MINT_SOFT);

        double savingsPercent = app.AppContext.analytics.getSavingsPercentage();
        JLabel summaryLabel = new JLabel(
            "Summary: net savings "
            + UITheme.formatMoney(java.math.BigDecimal.valueOf(totalSavings))
            + String.format(" (%.1f%% of income). Highest spending category: ", savingsPercent)
            + highestCategory + "."
        );

        summaryLabel.setFont(
            UITheme.font(Font.BOLD, 15)
        );

        summaryLabel.setForeground(darkGreen);

        summaryPanel.add(summaryLabel, BorderLayout.CENTER);

        centerPanel.add(summaryPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // CLOSE BUTTON
        JButton closeButton = new RoundedButton("Close");

        closeButton.setBackground(darkGreen);
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(UITheme.font(Font.BOLD, 14));
        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(false);
        closeButton.setPreferredSize(new Dimension(120, 38));

        closeButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setBackground(background);
        bottomPanel.add(closeButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    // CREATE SUMMARY CARD
    private JPanel createCard(
        String title,
        String amount,
        Color cardColor
    ) {

        JPanel card = new RoundedPanel(null, 16);
        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(cardColor);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.font(Font.PLAIN, 15));

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(
            UITheme.font(Font.BOLD, 23)
        );
        amountLabel.setForeground(darkGreen);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(amountLabel);

        return card;
    }

    // CREATE CHART CONTAINER
    private JPanel createChartContainer(String title) {

        JPanel panel = new RoundedPanel(new BorderLayout(10, 10), 15);

        JLabel label = new JLabel(title);
        label.setFont(UITheme.font(Font.BOLD, 18));
        label.setForeground(darkGreen);

        panel.add(label, BorderLayout.NORTH);

        return panel;
    }

    // BAR CHART
    class BarChartPanel extends JPanel {

        double income;
        double expense;

        BarChartPanel(double income, double expense) {
            this.income = income;
            this.expense = expense;
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(400, 300));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();

            int baseY = height - 55;
            int chartTop = 35;
            int chartHeight = baseY - chartTop;

            double max = Math.max(income, expense) * 1.2;

            int barWidth = 65;

            int incomeHeight =
                (int) (income / max * chartHeight);

            int expenseHeight =
                (int) (expense / max * chartHeight);

            int incomeX = width / 2 - 95;
            int expenseX = width / 2 + 30;

            // BASE LINE
            g2.setColor(Color.GRAY);
            g2.drawLine(
                35, baseY, width - 25, baseY
            );

            // INCOME BAR
            g2.setColor(lightGreen);

            g2.fillRoundRect(
                incomeX,
                baseY - incomeHeight,
                barWidth,
                incomeHeight,
                12, 12
            );

            // EXPENSE BAR
            g2.setColor(new Color(220, 90, 90));

            g2.fillRoundRect(
                expenseX,
                baseY - expenseHeight,
                barWidth,
                expenseHeight,
                12, 12
            );

            // AMOUNT LABELS
            g2.setColor(darkText);
            g2.setFont(UITheme.font(Font.BOLD, 12));

            g2.drawString(
                "₹" + String.format("%.0f", income),
                incomeX - 3,
                baseY - incomeHeight - 10
            );

            g2.drawString(
                "₹" + String.format("%.0f", expense),
                expenseX - 3,
                baseY - expenseHeight - 10
            );

            // CATEGORY LABELS
            g2.setFont(UITheme.font(Font.PLAIN, 13));

            g2.drawString(
                "Income", incomeX + 5, baseY + 22
            );

            g2.drawString(
                "Expenses", expenseX - 5, baseY + 22
            );

            g2.dispose();
        }
    }

    // PIE CHART
    class PieChartPanel extends JPanel {

        String[] labels;
        double[] values;

        Color[] chartColors = {
            UITheme.EMERALD,
            new Color(72, 140, 190),
            new Color(235, 170, 75),
            new Color(165, 110, 180),
            new Color(210, 100, 100),
            new Color(45, 190, 170),
            new Color(120, 120, 200),
            new Color(148, 163, 184)
        };

        PieChartPanel(String[] labels, double[] values) {

            this.labels = labels;
            this.values = values;

            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(400, 300));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            double total = 0;

            for (double value : values) {
                total += value;
            }

            if (total <= 0) {
                g2.setFont(UITheme.font(Font.PLAIN, 14));
                g2.setColor(UITheme.MUTED);
                g2.drawString("No expenses recorded yet.", 20, 40);
                g2.dispose();
                return;
            }

            int diameter = Math.min(
                180, Math.min(getWidth() - 40, getHeight() - 90)
            );

            diameter = Math.max(diameter, 80);

            int x = (getWidth() - diameter) / 2;
            int y = 10;

            double startAngle = 90;

            // DRAW PIE CHART
            for (int i = 0; i < values.length; i++) {

                double angle = values[i] / total * 360;

                g2.setColor(chartColors[i % chartColors.length]);

                g2.fill(new Arc2D.Double(
                    x, y, diameter, diameter,
                    startAngle, -angle, Arc2D.PIE
                ));

                startAngle -= angle;
            }

            // DRAW LEGEND
            int legendY = diameter + 30;
            int legendX = 20;

            g2.setFont(UITheme.font(Font.PLAIN, 12));

            for (int i = 0; i < labels.length; i++) {

                int col = i % 2;
                int row = i / 2;

                int currentX = legendX + col * 180;
                int currentY = legendY + row * 23;

                g2.setColor(chartColors[i % chartColors.length]);

                g2.fillRect(
                    currentX,
                    currentY - 10,
                    12,
                    12
                );

                g2.setColor(darkText);

                g2.drawString(
                    labels[i] + " (" + Math.round(values[i] / total * 100) + "%)",
                    currentX + 18,
                    currentY
                );
            }

            g2.dispose();
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Analytics();
        });
    }
}
