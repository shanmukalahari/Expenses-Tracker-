package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Donut chart of expenses by category, with a legend. */
public class DonutChart extends JPanel {

    private static final Color[] COLOURS = {
        UITheme.EMERALD,
        new Color(45, 190, 170),
        new Color(245, 158, 11),
        new Color(59, 130, 246),
        new Color(139, 92, 246),
        new Color(148, 163, 184)
    };

    private final List<String> labels = new ArrayList<>();
    private final List<Double> amounts = new ArrayList<>();
    private double total = 0;

    public DonutChart(Map<String, BigDecimal> values) {
        double others = 0;
        // Largest categories first; anything beyond five is grouped together
        List<Map.Entry<String, BigDecimal>> sorted = new ArrayList<>(values.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for (Map.Entry<String, BigDecimal> entry : sorted) {
            double amount = entry.getValue().doubleValue();
            if (amount <= 0) {
                continue;
            }
            total += amount;
            if (sorted.size() <= COLOURS.length || labels.size() < COLOURS.length - 1) {
                labels.add(entry.getKey());
                amounts.add(amount);
            } else {
                others += amount;
            }
        }
        if (others > 0) {
            labels.add("Remaining");
            amounts.add(others);
        }
        setOpaque(false);
        setPreferredSize(new Dimension(300, 170));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(UITheme.font(Font.PLAIN, 12));

        if (total <= 0) {
            g2.setColor(UITheme.MUTED);
            g2.drawString("No expense data yet", 10, getHeight() / 2);
            g2.dispose();
            return;
        }

        int diameter = Math.max(60,
                Math.min(getHeight() - 20, getWidth() - 170));
        diameter = Math.min(diameter, 160);
        int y = (getHeight() - diameter) / 2;

        double startAngle = 90;
        for (int i = 0; i < amounts.size(); i++) {
            double angle = amounts.get(i) / total * 360;
            g2.setColor(COLOURS[i]);
            g2.fill(new Arc2D.Double(0, y, diameter, diameter,
                    startAngle, -angle, Arc2D.PIE));
            startAngle -= angle;
        }

        // The hole in the middle
        int hole = diameter * 58 / 100;
        g2.setColor(UITheme.CARD);
        g2.fillOval((diameter - hole) / 2, y + (diameter - hole) / 2, hole, hole);

        // Legend with percentages
        int legendX = diameter + 18;
        int legendY = (getHeight() - labels.size() * 24) / 2 + 16;
        for (int i = 0; i < labels.size(); i++) {
            g2.setColor(COLOURS[i]);
            g2.fillRoundRect(legendX, legendY - 9, 10, 10, 4, 4);

            String percent = Math.round(amounts.get(i) / total * 100) + "%";
            int percentX = getWidth() - g2.getFontMetrics().stringWidth(percent) - 2;
            g2.setColor(UITheme.TEXT);
            Graphics2D clipped = (Graphics2D) g2.create();
            clipped.clipRect(legendX, legendY - 16,
                    Math.max(0, percentX - legendX - 6), 22);
            clipped.drawString(labels.get(i), legendX + 18, legendY);
            clipped.dispose();

            g2.setColor(UITheme.MUTED);
            g2.drawString(percent, percentX, legendY);
            legendY += 24;
        }
        g2.dispose();
    }
}
