
// package gui;

// import javax.swing.*;
// import java.awt.*;

// public class RegisterFrame extends JFrame {

//     Color darkGreen = new Color(23, 78, 58);
//     Color lightGreen = new Color(39, 134, 94);
//     Color background = new Color(248, 250, 248);

//     public RegisterFrame() {

//         setTitle("SpendWise - Registration");
//         setSize(1000, 650);
//         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         setLocationRelativeTo(null);
//         setResizable(false);

//         JPanel mainPanel = new JPanel(new GridLayout(1, 2));

//         // LEFT PANEL
//         JPanel leftPanel = new JPanel(new GridBagLayout());
//         leftPanel.setBackground(darkGreen);

//         JLabel logo = new JLabel("SpendWise");
//         logo.setFont(new Font("Arial", Font.BOLD, 38));
//         logo.setForeground(Color.WHITE);

//         JLabel tagline = new JLabel("Start managing your money!");
//         tagline.setForeground(Color.WHITE);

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

//         JLabel heading = new JLabel("Create Account");
//         heading.setFont(new Font("Arial", Font.BOLD, 28));
//         heading.setForeground(darkGreen);

//         JLabel nameLabel = new JLabel("Full Name");
//         JTextField nameField = new JTextField(20);

//         JLabel emailLabel = new JLabel("Email");
//         JTextField emailField = new JTextField(20);

//         JLabel userLabel = new JLabel("Username");
//         JTextField usernameField = new JTextField(20);

//         JLabel passLabel = new JLabel("Password");
//         JPasswordField passwordField = new JPasswordField(20);

//         JLabel confirmLabel = new JLabel("Confirm Password");
//         JPasswordField confirmField = new JPasswordField(20);

//         JButton registerButton = new JButton("Create Account");
//         registerButton.setBackground(lightGreen);
//         registerButton.setForeground(Color.WHITE);
//         registerButton.setFocusPainted(false);

//         JLabel backLabel = new JLabel("Already registered? Back to Login");
//         backLabel.setForeground(darkGreen);

//         // FIELD SIZES
//         JTextField[] fields = {
//             nameField, emailField, usernameField,
//             passwordField, confirmField
//         };

//         for (JTextField field : fields) {
//             field.setMaximumSize(new Dimension(300, 32));
//         }

//         // ALIGNMENT
//         JComponent[] components = {
//             heading, nameLabel, nameField,
//             emailLabel, emailField,
//             userLabel, usernameField,
//             passLabel, passwordField,
//             confirmLabel, confirmField,
//             registerButton, backLabel
//         };

//         for (JComponent component : components) {
//             component.setAlignmentX(Component.LEFT_ALIGNMENT);
//         }

//         registerButton.setMaximumSize(new Dimension(300, 38));

//         // REGISTRATION FUNCTIONALITY
//         registerButton.addActionListener(e -> {

//             String name = nameField.getText().trim();
//             String email = emailField.getText().trim();
//             String username = usernameField.getText().trim();

//             String password = new String(passwordField.getPassword());
//             String confirm = new String(confirmField.getPassword());

//             if (name.isEmpty() || email.isEmpty() ||
//                 username.isEmpty() || password.isEmpty() ||
//                 confirm.isEmpty()) {

//                 JOptionPane.showMessageDialog(
//                     this, "Please fill in all fields!"
//                 );

//             } else if (!email.contains("@") || !email.contains(".")) {

//                 JOptionPane.showMessageDialog(
//                     this, "Please enter a valid email!"
//                 );

//             } else if (!password.equals(confirm)) {

//                 JOptionPane.showMessageDialog(
//                     this, "Passwords do not match!"
//                 );

//             } else {

//                 JOptionPane.showMessageDialog(
//                     this, "Registration Successful!"
//                 );
//             }
//         });

//         // BACK TO LOGIN
//         backLabel.setCursor(
//             Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
//         );

//         backLabel.addMouseListener(new java.awt.event.MouseAdapter() {

//             public void mouseClicked(java.awt.event.MouseEvent e) {
//                 dispose();
//                 new LoginFrame();
//             }
//         });

//         // ADD COMPONENTS
//         formPanel.add(heading);
//         formPanel.add(Box.createVerticalStrut(15));

//         formPanel.add(nameLabel);
//         formPanel.add(nameField);
//         formPanel.add(Box.createVerticalStrut(10));

//         formPanel.add(emailLabel);
//         formPanel.add(emailField);
//         formPanel.add(Box.createVerticalStrut(10));

//         formPanel.add(userLabel);
//         formPanel.add(usernameField);
//         formPanel.add(Box.createVerticalStrut(10));

//         formPanel.add(passLabel);
//         formPanel.add(passwordField);
//         formPanel.add(Box.createVerticalStrut(10));

//         formPanel.add(confirmLabel);
//         formPanel.add(confirmField);
//         formPanel.add(Box.createVerticalStrut(20));

//         formPanel.add(registerButton);
//         formPanel.add(Box.createVerticalStrut(15));
//         formPanel.add(backLabel);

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

public class RegisterFrame extends JFrame {

    Color darkGreen = UITheme.PRIMARY;
    Color lightGreen = UITheme.EMERALD;
    Color background = UITheme.BACKGROUND;

    public RegisterFrame() {

        setTitle("SpendWise - Registration");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT PANEL
        JPanel leftPanel = new BrandPanel();

        JLabel logo = new JLabel("SpendWise");
        JLabel tagline = new JLabel("Start managing your money!");

        JPanel branding = BrandPanel.createBranding(logo, tagline);

        leftPanel.add(branding);

        // RIGHT PANEL
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(background);

        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Create Account");
        heading.setFont(UITheme.font(Font.BOLD, 28));
        heading.setForeground(darkGreen);

        JLabel nameLabel = new JLabel("Full Name");
        JTextField nameField = new RoundedTextField(20);

        JLabel emailLabel = new JLabel("Email");
        JTextField emailField = new RoundedTextField(20);

        JLabel userLabel = new JLabel("Username");
        JTextField usernameField = new RoundedTextField(20);

        JLabel passLabel = new JLabel("Password");
        JPasswordField passwordField = new RoundedPasswordField(20);

        JLabel confirmLabel = new JLabel("Confirm Password");
        JPasswordField confirmField = new RoundedPasswordField(20);

        JButton registerButton = new RoundedButton("Create Account");
        registerButton.setBackground(lightGreen);
        registerButton.setFont(UITheme.font(Font.BOLD, 15));

        JLabel backLabel = new JLabel("Already registered? Back to Login");
        backLabel.setForeground(darkGreen);
        backLabel.setFont(UITheme.font(Font.BOLD, 13));

        // LABEL STYLE
        JLabel[] labels = {
            nameLabel, emailLabel, userLabel, passLabel, confirmLabel
        };

        for (JLabel label : labels) {
            label.setFont(UITheme.font(Font.BOLD, 13));
            label.setForeground(UITheme.TEXT);
            label.setBorder(BorderFactory.createEmptyBorder(0, 0, 4, 0));
        }

        // FIELD SIZES
        JTextField[] fields = {
            nameField, emailField, usernameField,
            passwordField, confirmField
        };

        for (JTextField field : fields) {
            field.setPreferredSize(new Dimension(320, 38));
            field.setMaximumSize(new Dimension(320, 38));
        }

        // ALIGNMENT
        JComponent[] components = {
            heading, nameLabel, nameField,
            emailLabel, emailField,
            userLabel, usernameField,
            passLabel, passwordField,
            confirmLabel, confirmField,
            registerButton, backLabel
        };

        for (JComponent component : components) {
            component.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        registerButton.setPreferredSize(new Dimension(320, 44));
        registerButton.setMaximumSize(new Dimension(320, 44));

        // REGISTRATION FUNCTIONALITY
        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String username = usernameField.getText().trim();

            String password = new String(passwordField.getPassword());
            String confirm = new String(confirmField.getPassword());

            if (name.isEmpty() || email.isEmpty() ||
                username.isEmpty() || password.isEmpty() ||
                confirm.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill in all fields!"
                );

            } else if (!email.contains("@") || !email.contains(".")) {

                JOptionPane.showMessageDialog(
                    this, "Please enter a valid email!"
                );

            } else if (!password.equals(confirm)) {

                JOptionPane.showMessageDialog(
                    this, "Passwords do not match!"
                );

            } else {

                JOptionPane.showMessageDialog(
                    this, "Registration Successful!"
                );
            }
        });

        // BACK TO LOGIN
        backLabel.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        backLabel.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent e) {
                dispose();
                new LoginFrame();
            }
        });

        // ADD COMPONENTS
        formPanel.add(heading);
        formPanel.add(Box.createVerticalStrut(15));

        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(userLabel);
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(passLabel);
        formPanel.add(passwordField);
        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(confirmLabel);
        formPanel.add(confirmField);
        formPanel.add(Box.createVerticalStrut(20));

        formPanel.add(registerButton);
        formPanel.add(Box.createVerticalStrut(15));
        formPanel.add(backLabel);

        // White card around the form
        JPanel formCard = new RoundedPanel(new BorderLayout(), 24);
        formCard.add(formPanel);
        rightPanel.add(formCard);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);

        setVisible(true);
    }
}
