package gui;

import javax.swing.*;
import java.awt.*;

/** Rounded progress bar: green when safe, amber from 75%, red from 100%. */
public class BudgetProgressBar extends JProgressBar {

    public BudgetProgressBar(int percentUsed) {
        super(0, 100);
        setValue(Math.min(percentUsed, 100));
        setForeground(percentUsed >= 100 ? UITheme.DANGER
                : percentUsed >= 75 ? UITheme.WARNING : UITheme.TEAL);
        setPreferredSize(new Dimension(200, 12));
        setBorderPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        int height = Math.min(getHeight(), 12);
        g2.setColor(new Color(229, 239, 234));
        g2.fillRoundRect(0, 0, getWidth(), height, height, height);

        int filled = (int) (getWidth() * getPercentComplete());
        if (filled > 0) {
            g2.setColor(getForeground());
            g2.fillRoundRect(0, 0, Math.max(filled, height), height, height, height);
        }
        g2.dispose();
    }
}
