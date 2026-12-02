package gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

/** Sidebar menu button. The active one gets a highlight and an accent bar. */
public class NavButton extends JButton {

    private final boolean active;

    public NavButton(String text, boolean active) {
        super(text);
        this.active = active;
        setForeground(active ? Color.WHITE : new Color(200, 228, 217));
        setFont(UITheme.font(active ? Font.BOLD : Font.PLAIN, 15));
        setHorizontalAlignment(SwingConstants.LEFT);
        setBorder(BorderFactory.createEmptyBorder(0, 24, 0, 12));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setRolloverEnabled(true);
    }

    @Override
    public void updateUI() {
        setUI(new BasicButtonUI());
        setContentAreaFilled(false);
    }

    @Override
    public boolean isOpaque() {
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if (active || getModel().isRollover() || isFocusOwner()) {
            g2.setColor(new Color(255, 255, 255, active ? 34 : 18));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
        }
        if (active) {
            g2.setColor(new Color(52, 211, 153));
            g2.fillRoundRect(8, 12, 5, getHeight() - 24, 5, 5);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
