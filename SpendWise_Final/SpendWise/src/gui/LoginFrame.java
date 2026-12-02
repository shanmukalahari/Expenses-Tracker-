
// package gui;

// import javax.swing.*;
// import java.awt.*;

// public class LoginFrame extends JFrame {

//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(248, 250, 248);

//     public LoginFrame() {

//         setTitle("SpendWise - Login");
//         setSize(1000, 650);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);
//         setResizable(false);

//         JPanel mainPanel = new JPanel(new GridLayout(1, 2));

//         // LEFT PANEL
//         JPanel leftPanel = new JPanel(new GridBagLayout());
//         leftPanel.setBackground(darkGreen);

//         JLabel logo = new JLabel("SpendWise");
//         logo.setForeground(Color.WHITE);
//         logo.setFont(new Font("Arial", Font.BOLD, 38));

//         JLabel tagline = new JLabel("Take control of your money.");
//         tagline.setForeground(Color.WHITE);
//         tagline.setFont(new Font("Arial", Font.PLAIN, 17));

//         JPanel branding = new JPanel();
//         branding.setBackground(darkGreen);
//         branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

//         logo.setAlignmentX(Component.CENTER_ALIGNMENT);
//         tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

//         branding.add(logo);
//         branding.add(Box.createVerticalStrut(15));
//         branding.add(tagline);

//         leftPanel.add(branding);

//         // RIGHT PANEL
//         JPanel rightPanel = new JPanel(new GridBagLayout());
//         rightPanel.setBackground(background);

//         JPanel formPanel = new JPanel();
//         formPanel.setBackground(background);
//         formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

//         JLabel heading = new JLabel("Welcome Back!");
//         heading.setFont(new Font("Arial", Font.BOLD, 30));
//         heading.setForeground(darkGreen);

//         JLabel subtitle = new JLabel("Login to manage your finances.");

//         JLabel userLabel = new JLabel("Username");
//         JTextField username = new JTextField(20);
//         username.setMaximumSize(new Dimension(300, 38));

//         JLabel passLabel = new JLabel("Password");
//         JPasswordField password = new JPasswordField(20);
//         password.setMaximumSize(new Dimension(300, 38));

//         JButton loginButton = new JButton("Login");
//         loginButton.setBackground(lightGreen);
//         loginButton.setForeground(Color.WHITE);
//         loginButton.setFont(new Font("Arial", Font.BOLD, 15));
//         loginButton.setFocusPainted(false);
//         loginButton.setMaximumSize(new Dimension(300, 40));

//         // LOGIN BUTTON FUNCTIONALITY
//         loginButton.addActionListener(e -> {

//             String user = username.getText().trim();
//             String pass = new String(password.getPassword());

//             if (user.isEmpty() || pass.isEmpty()) {

//                 JOptionPane.showMessageDialog(
//                     this,
//                     "Please enter both username and password!"
//                 );

//             } else if (user.equals("admin") && pass.equals("1234")) {

//                 JOptionPane.showMessageDialog(
//                     this,
//                     "Login Successful! Welcome to SpendWise."
//                 );
//                 dispose();
//                 new Dashboard(app.AppContext.dashboardData);

//             } else {

//                 JOptionPane.showMessageDialog(
//                     this,
//                     "Invalid username or password!"
//                 );
//             }
//         });

//         JLabel registerLabel = new JLabel("New user? Register here");
//         registerLabel.setForeground(darkGreen);

//         registerLabel.setCursor(
//             Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
//         );
//         registerLabel.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent e) {
//                 dispose();
//                 new RegisterFrame();
//             }
//         });

//         // ALIGNMENT
        
//         JComponent[] components = {
//              heading, subtitle, userLabel, username,
//              passLabel, password, loginButton, registerLabel
//         };
        
//         for (JComponent c : components) {
//             c.setAlignmentX(Component.LEFT_ALIGNMENT);
//         }

//         // ADD COMPONENTS
//         formPanel.add(heading);
//         formPanel.add(Box.createVerticalStrut(10));
//         formPanel.add(subtitle);
//         formPanel.add(Box.createVerticalStrut(35));
//         formPanel.add(userLabel);
//         formPanel.add(Box.createVerticalStrut(8));
//         formPanel.add(username);
//         formPanel.add(Box.createVerticalStrut(20));
//         formPanel.add(passLabel);
//         formPanel.add(Box.createVerticalStrut(8));
//         formPanel.add(password);
//         formPanel.add(Box.createVerticalStrut(30));
//         formPanel.add(loginButton);
//         formPanel.add(Box.createVerticalStrut(20));
//         formPanel.add(registerLabel);

//         rightPanel.add(formPanel);

//         mainPanel.add(leftPanel);
//         mainPanel.add(rightPanel);

//         add(mainPanel);

//         setVisible(true);
//     }
// }

package gui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;

    public LoginFrame() {

        setTitle("SpendWise - Login");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT PANEL
        JPanel leftPanel = new BrandPanel();

        JLabel logo = new JLabel("SpendWise");
        JLabel tagline = new JLabel("Take control of your money.");

        JPanel branding = BrandPanel.createBranding(logo, tagline);

        leftPanel.add(branding);

        // RIGHT PANEL
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(background);

        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Welcome Back!");
        heading.setFont(UITheme.font(Font.BOLD, 30));
        heading.setForeground(darkGreen);

        JLabel subtitle = new JLabel("Login to manage your finances.");
        subtitle.setFont(UITheme.font(Font.PLAIN, 14));
        subtitle.setForeground(UITheme.MUTED);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(UITheme.font(Font.BOLD, 13));
        userLabel.setForeground(UITheme.TEXT);
        JTextField username = new RoundedTextField(20);
        username.setPreferredSize(new Dimension(320, 44));
        username.setMaximumSize(new Dimension(320, 44));

        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(UITheme.font(Font.BOLD, 13));
        passLabel.setForeground(UITheme.TEXT);
        JPasswordField password = new RoundedPasswordField(20);
        password.setPreferredSize(new Dimension(320, 44));
        password.setMaximumSize(new Dimension(320, 44));

        JButton loginButton = new RoundedButton("Login");
        loginButton.setBackground(lightGreen);
        loginButton.setFont(UITheme.font(Font.BOLD, 15));
        loginButton.setPreferredSize(new Dimension(320, 46));
        loginButton.setMaximumSize(new Dimension(320, 46));

        // LOGIN BUTTON FUNCTIONALITY
        loginButton.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter both username and password!"
                );

            } else if (user.equals("admin") && pass.equals("1234")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Login Successful! Welcome to SpendWise."
                );
                dispose();
                new Dashboard(app.AppContext.dashboardData);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password!"
                );
            }
        });

        JLabel registerLabel = new JLabel("New user? Register here");
        registerLabel.setForeground(darkGreen);
        registerLabel.setFont(UITheme.font(Font.BOLD, 13));

        registerLabel.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        registerLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                dispose();
                new RegisterFrame();
            }
        });

        // ALIGNMENT
        
        JComponent[] components = {
             heading, subtitle, userLabel, username,
             passLabel, password, loginButton, registerLabel
        };
        
        for (JComponent c : components) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        // ADD COMPONENTS
        formPanel.add(heading);
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(subtitle);
        formPanel.add(Box.createVerticalStrut(35));
        formPanel.add(userLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(username);
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(passLabel);
        formPanel.add(Box.createVerticalStrut(8));
        formPanel.add(password);
        formPanel.add(Box.createVerticalStrut(30));
        formPanel.add(loginButton);
        formPanel.add(Box.createVerticalStrut(20));
        formPanel.add(registerLabel);

        // White card around the form
        JPanel formCard = new RoundedPanel(new BorderLayout(), 36);
        formCard.add(formPanel);
        rightPanel.add(formCard);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);

        setVisible(true);
    }

    // PROGRAM START
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
