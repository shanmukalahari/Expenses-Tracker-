package gui;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** All colours, fonts and common styling live here. Change them once, everywhere updates. */
public final class UITheme {

    // Brand colours
    public static final Color PRIMARY = new Color(6, 95, 70);        // deep emerald
    public static final Color PRIMARY_DARK = new Color(4, 63, 47);
    public static final Color EMERALD = new Color(4, 120, 87);
    public static final Color TEAL = new Color(13, 148, 136);
    public static final Color MINT = new Color(209, 250, 229);       // light green accent
    public static final Color MINT_SOFT = new Color(236, 253, 245);

    // Neutrals
    public static final Color BACKGROUND = new Color(245, 249, 247); // off-white
    public static final Color CARD = Color.WHITE;
    public static final Color BORDER = new Color(222, 232, 227);
    public static final Color TEXT = new Color(22, 38, 32);
    public static final Color MUTED = new Color(91, 110, 102);

    // Status colours
    public static final Color DANGER = new Color(185, 28, 28);
    public static final Color DANGER_SOFT = new Color(254, 236, 236);
    public static final Color WARNING = new Color(217, 119, 6);

    private static final String FONT_FAMILY = chooseFontFamily();

    private UITheme() {
    }

    // Segoe UI on Windows; Java's standard font elsewhere
    private static String chooseFontFamily() {
        String[] installed = GraphicsEnvironment
                .getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        for (String family : installed) {
            if (family.equals("Segoe UI")) {
                return family;
            }
        }
        return Font.SANS_SERIF;
    }

    public static Font font(int style, int size) {
        return new Font(FONT_FAMILY, style, size);
    }

    /** Formats money for display, e.g. ₹25,000 or -₹1,500.50 */
    public static String formatMoney(BigDecimal amount) {
        boolean whole = amount.stripTrailingZeros().scale() <= 0;
        DecimalFormat format = new DecimalFormat(
                whole ? "#,##0" : "#,##0.00",
                DecimalFormatSymbols.getInstance(Locale.US));
        String sign = amount.signum() < 0 ? "-" : "";
        return sign + "\u20B9" + format.format(amount.abs());
    }

    /** Flat, modern look for drop-down lists. */
    public static void styleComboBox(JComboBox<?> box) {
        box.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton("\u25BE");
                arrow.setFont(font(Font.PLAIN, 14));
                arrow.setForeground(PRIMARY);
                arrow.setBackground(CARD);
                arrow.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                arrow.setContentAreaFilled(false);
                arrow.setFocusPainted(false);
                return arrow;
            }

            // No heavy blue block behind the selected value
            @Override
            public void paintCurrentValueBackground(
                    Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(CARD);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(
                    Graphics g, Rectangle bounds, boolean hasFocus) {
                super.paintCurrentValue(g, bounds, false);
            }

            @Override
            public void installUI(JComponent component) {
                super.installUI(component);
                listBox.setSelectionBackground(MINT);
                listBox.setSelectionForeground(TEXT);
            }
        });
        box.setBackground(CARD);
        box.setForeground(TEXT);
        box.setFont(font(Font.PLAIN, 14));
        box.setBorder(comboBorder(BORDER));

        // Green outline shows which box has keyboard focus
        box.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                box.setBorder(comboBorder(TEAL));
            }

            @Override
            public void focusLost(FocusEvent e) {
                box.setBorder(comboBorder(BORDER));
            }
        });
    }

    private static Border comboBorder(Color colour) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colour),
                BorderFactory.createEmptyBorder(2, 6, 2, 2));
    }

    /** Common table design used by every screen. */
    public static void styleTable(JTable table) {
        table.setRowHeight(Math.max(table.getRowHeight(), 40));
        table.setFont(font(Font.PLAIN, 14));
        table.setForeground(TEXT);
        table.setBackground(CARD);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(BORDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(MINT);
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);
        table.setDefaultRenderer(Object.class, new CellRenderer());

        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 40));
        table.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focused, int row, int column) {
                super.getTableCellRendererComponent(t, value, false, false, row, column);
                setFont(font(Font.BOLD, 13));
                setForeground(PRIMARY);
                setBackground(MINT_SOFT);
                setHorizontalAlignment(alignmentFor(t, column));
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
                        BorderFactory.createEmptyBorder(0, 14, 0, 14)));
                return this;
            }
        });
    }

    public static JScrollPane wrapTable(JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER));
        scrollPane.getViewport().setBackground(CARD);
        return scrollPane;
    }

    // Money columns on the dashboard are right-aligned (their header says "Amount (₹)")
    private static int alignmentFor(JTable table, int column) {
        return table.getColumnName(column).equals("Amount (\u20B9)")
                ? SwingConstants.RIGHT : SwingConstants.LEFT;
    }

    // Adds padding, striped rows and green/red highlighting
    private static class CellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean selected, boolean focused, int row, int column) {
            super.getTableCellRendererComponent(
                    table, value, selected, false, row, column);
            setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));
            setHorizontalAlignment(alignmentFor(table, column));
            if (!selected) {
                setBackground(row % 2 == 0 ? CARD : new Color(250, 252, 251));
            }

            String name = table.getColumnName(column);
            String text = value == null ? "" : value.toString();
            Color colour = TEXT;
            if (name.startsWith("Amount") || name.equals("Type")
                    || name.equals("Status") || name.equals("Remaining")) {
                if (text.startsWith("+") || text.equals("Income")
                        || text.equals("Within Budget")) {
                    colour = EMERALD;
                } else if (text.startsWith("-") || text.equals("Expense")
                        || text.equals("Over Budget")) {
                    colour = DANGER;
                }
            }
            setForeground(colour);
            return this;
        }
    }
}
