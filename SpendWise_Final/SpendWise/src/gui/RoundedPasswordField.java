package gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicPasswordFieldUI;
import java.awt.*;

/** A JPasswordField with rounded corners and a green outline when focused. */
public class RoundedPasswordField extends JPasswordField {

    public RoundedPasswordField(int columns) {
        super(columns);
        setFont(UITheme.font(Font.PLAIN, 14));
        setForeground(UITheme.TEXT);
        setCaretColor(UITheme.PRIMARY);
        setSelectionColor(UITheme.MINT);
        setSelectedTextColor(UITheme.TEXT);
        setEchoChar('\u2022');
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
    }

    @Override
    public void updateUI() {
        setUI(new BasicPasswordFieldUI());
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(UITheme.CARD);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        boolean focused = isFocusOwner();
        g2.setColor(focused ? UITheme.TEAL : new Color(196, 213, 205));
        g2.setStroke(new BasicStroke(focused ? 2f : 1f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
        g2.dispose();
    }
}
