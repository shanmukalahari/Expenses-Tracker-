package gui;

import javax.swing.*;
import java.awt.*;

/** Green left-hand panel shared by the Login and Registration pages. */
public class BrandPanel extends JPanel {

    public BrandPanel() {
        super(new GridBagLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setPaint(new GradientPaint(0, 0, UITheme.PRIMARY_DARK,
                getWidth(), getHeight(), new Color(9, 122, 98)));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Soft decorative circles
        g2.setColor(new Color(255, 255, 255, 14));
        g2.fillOval(getWidth() - 190, -110, 300, 300);
        g2.fillOval(-130, getHeight() - 180, 320, 320);
        g2.dispose();
    }

    /** Logo, tagline and feature list shown in the middle of the panel. */
    public static JPanel createBranding(JLabel logo, JLabel tagline) {
        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        logo.setFont(UITheme.font(Font.BOLD, 42));
        logo.setForeground(Color.WHITE);
        tagline.setFont(UITheme.font(Font.PLAIN, 18));
        tagline.setForeground(UITheme.MINT);

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        branding.add(logo);
        branding.add(Box.createVerticalStrut(12));
        branding.add(tagline);
        branding.add(Box.createVerticalStrut(36));

        String[] features = {
            "Track income and expenses",
            "Plan category budgets",
            "Understand your spending"
        };
        // Bullets are left-aligned with each other, and centred as a group
        JPanel list = new JPanel(new GridLayout(0, 1, 0, 10));
        list.setOpaque(false);

        for (String feature : features) {
            JLabel label = new JLabel("\u2022  " + feature);
            label.setFont(UITheme.font(Font.PLAIN, 14));
            label.setForeground(new Color(214, 238, 229));
            list.add(label);
        }
        list.setMaximumSize(list.getPreferredSize());
        list.setAlignmentX(Component.CENTER_ALIGNMENT);
        branding.add(list);
        return branding;
    }
}
