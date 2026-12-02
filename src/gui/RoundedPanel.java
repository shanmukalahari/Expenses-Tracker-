package gui;

import javax.swing.*;
import java.awt.*;

/** A card: rounded corners, thin border and a soft shadow. Fill colour = setBackground(). */
public class RoundedPanel extends JPanel {

    private static final int SHADOW = 4;
    private static final int ARC = 18;

    public RoundedPanel(LayoutManager layout, int padding) {
        super(layout);
        setOpaque(false);
        setBackground(UITheme.CARD);
        setBorder(BorderFactory.createEmptyBorder(
                padding, padding + SHADOW, padding + SHADOW, padding + SHADOW));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth() - SHADOW * 2;
        int height = getHeight() - SHADOW;

        // Shadow: a few faint layers
        g2.setColor(new Color(6, 60, 45, 7));
        for (int i = SHADOW; i >= 1; i--) {
            g2.fillRoundRect(SHADOW - i, i, width + i * 2, height,
                    ARC + i, ARC + i);
        }

        g2.setColor(getBackground());
        g2.fillRoundRect(SHADOW, 0, width, height - 1, ARC, ARC);
        g2.setColor(UITheme.BORDER);
        g2.drawRoundRect(SHADOW, 0, width - 1, height - 1, ARC, ARC);
        g2.dispose();
        super.paintComponent(g);
    }
}
