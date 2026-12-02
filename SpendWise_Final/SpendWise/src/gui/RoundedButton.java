package gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

/** A rounded button with a hover effect. Fill colour = setBackground(). */
public class RoundedButton extends JButton {

    public RoundedButton(String text) {
        super(text);
        setBackground(UITheme.PRIMARY);
        setForeground(Color.WHITE);
        setFont(UITheme.font(Font.BOLD, 14));
        setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setRolloverEnabled(true);
    }

    // Same appearance on every Look and Feel
    @Override
    public void updateUI() {
        setUI(new BasicButtonUI());
        setContentAreaFilled(false);
    }

    // Keeps the corners transparent
    @Override
    public boolean isOpaque() {
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Color fill = getBackground();
        if (getModel().isPressed()) {
            fill = fill.darker();
        } else if (getModel().isRollover()) {
            fill = blend(fill, Color.BLACK, 0.10);
        }
        g2.setColor(fill);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);

        // Focus ring for keyboard users
        if (isFocusOwner()) {
            g2.setColor(new Color(153, 246, 228));
            g2.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 11, 11);
        }
        g2.dispose();
        super.paintComponent(g);
    }

    private static Color blend(Color a, Color b, double amount) {
        return new Color(
                (int) (a.getRed() * (1 - amount) + b.getRed() * amount),
                (int) (a.getGreen() * (1 - amount) + b.getGreen() * amount),
                (int) (a.getBlue() * (1 - amount) + b.getBlue() * amount));
    }
}
