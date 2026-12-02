package gui;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** Simple bar chart of spending per month. The last month is highlighted. */
public class MonthlyBarChart extends JPanel {

    private final Map<String, BigDecimal> values;

    public MonthlyBarChart(Map<String, BigDecimal> values) {
        this.values = new LinkedHashMap<>(values);
        setOpaque(false);
        setPreferredSize(new Dimension(380, 170));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(UITheme.font(Font.PLAIN, 11));
        FontMetrics metrics = g2.getFontMetrics();

        double max = 0;
        for (BigDecimal value : values.values()) {
            max = Math.max(max, value.doubleValue());
        }

        if (max <= 0) {
            g2.setColor(UITheme.MUTED);
            g2.drawString("No spending data yet", 10, getHeight() / 2);
            g2.dispose();
            return;
        }

        int top = 20;
        int baseY = getHeight() - 24;
        int chartHeight = baseY - top;

        // Grid lines
        g2.setColor(new Color(235, 241, 238));
        for (int i = 0; i <= 4; i++) {
            int y = baseY - chartHeight * i / 4;
            g2.drawLine(0, y, getWidth(), y);
        }

        int slot = getWidth() / values.size();
        int barWidth = Math.max(8, Math.min(34, slot / 2));
        int index = 0;

        for (Map.Entry<String, BigDecimal> entry : values.entrySet()) {
            int centre = slot * index + slot / 2;
            int barHeight = (int) (entry.getValue().doubleValue() / max * chartHeight);
            boolean latest = index == values.size() - 1;

            g2.setColor(latest ? UITheme.PRIMARY : new Color(153, 218, 205));
            if (barHeight > 0) {
                g2.fillRoundRect(centre - barWidth / 2, baseY - barHeight,
                        barWidth, barHeight, 10, 10);
                // Square off the bottom corners
                g2.fillRect(centre - barWidth / 2, baseY - Math.min(5, barHeight),
                        barWidth, Math.min(5, barHeight));
            }

            String amount = UITheme.formatMoney(entry.getValue());
            g2.setColor(latest ? UITheme.TEXT : UITheme.MUTED);
            if (metrics.stringWidth(amount) <= slot) {
                g2.drawString(amount, centre - metrics.stringWidth(amount) / 2,
                        baseY - barHeight - 6);
            }
            g2.drawString(entry.getKey(),
                    centre - metrics.stringWidth(entry.getKey()) / 2, baseY + 18);
            index++;
        }
        g2.dispose();
    }
}
