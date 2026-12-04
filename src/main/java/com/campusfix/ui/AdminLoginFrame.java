package com.campusfix.ui;

import com.campusfix.dao.AuthDAO;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class AdminLoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JCheckBox showPasswordCheckBox;

    private final Color NAVY = new Color(17, 43, 76);
    private final Color BLUE = new Color(37, 99, 235);
    private final Color LIGHT_BG = new Color(243, 247, 251);
    private final Color TEXT = new Color(30, 41, 59);
    private final Color MUTED = new Color(100, 116, 139);

    private final Font MAIN_FONT =
            new Font("Segoe UI", Font.PLAIN, 14);

    public AdminLoginFrame() {

        setTitle("CampusFix - Admin Portal");

        setSize(1000, 650);
        setMinimumSize(new Dimension(850, 580));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(LIGHT_BG);
        setLayout(new BorderLayout());

        add(createLeftPanel(), BorderLayout.WEST);
        add(createRightPanel(), BorderLayout.CENTER);
    }

    // LEFT BRANDING PANEL

    private JPanel createLeftPanel() {

        JPanel panel = new JPanel();
        panel.setBackground(NAVY);
        panel.setPreferredSize(new Dimension(390, 650));

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(45, 35, 35, 35));

        JLabel logo = new JLabel("CampusFix");

        logo.setFont(new Font("Segoe UI", Font.BOLD, 35));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel portal = new JLabel("ADMINISTRATION PORTAL");

        portal.setFont(new Font("Segoe UI", Font.BOLD, 12));
        portal.setForeground(new Color(190, 210, 235));
        portal.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(logo);
        panel.add(Box.createVerticalStrut(5));
        panel.add(portal);

        panel.add(Box.createVerticalStrut(90));

        JLabel heading1 = new JLabel("Manage Your Campus");
        JLabel heading2 = new JLabel("With Confidence.");

        heading1.setFont(new Font("Segoe UI", Font.BOLD, 27));
        heading2.setFont(new Font("Segoe UI", Font.BOLD, 27));

        heading1.setForeground(Color.WHITE);
        heading2.setForeground(Color.WHITE);

        heading1.setAlignmentX(Component.LEFT_ALIGNMENT);
        heading2.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(heading1);
        panel.add(heading2);

        panel.add(Box.createVerticalStrut(25));

        JLabel description = new JLabel(
            "<html>Manage complaints, monitor progress<br>" +
            "and improve campus facilities through<br>" +
            "one centralized administration portal.</html>"
        );

        description.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        description.setForeground(new Color(205, 220, 240));
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(description);

        panel.add(Box.createVerticalStrut(55));

        addFeature(panel, "01", "Manage Campus Complaints");
        addFeature(panel, "02", "Monitor Reports & Analytics");
        addFeature(panel, "03", "Track Complaint Resolution");

        panel.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("SECURE ADMINISTRATOR ACCESS");

        footer.setFont(new Font("Segoe UI", Font.BOLD, 11));
        footer.setForeground(new Color(190, 210, 235));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(footer);

        return panel;
    }

    private void addFeature(
            JPanel panel,
            String number,
            String description
    ) {

        JPanel row = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 12, 5
        ));

        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel numberLabel = new JLabel(number);

        numberLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        numberLabel.setForeground(new Color(147, 197, 253));

        JLabel textLabel = new JLabel(description);

        textLabel.setFont(MAIN_FONT);
        textLabel.setForeground(Color.WHITE);

        row.add(numberLabel);
        row.add(textLabel);

        panel.add(row);
        panel.add(Box.createVerticalStrut(15));
    }

    // RIGHT LOGIN PANEL

    private JPanel createRightPanel() {

        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(LIGHT_BG);

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(
                card, BoxLayout.Y_AXIS
        ));

        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1),
                new EmptyBorder(35, 38, 35, 38)
        ));

        card.setPreferredSize(new Dimension(440, 475));

        // LOGIN ICON

        JLabel icon = new JLabel("\uD83D\uDD12", SwingConstants.CENTER);

        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 35));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(12));

        // HEADING

        JLabel heading = new JLabel(
                "Admin Sign In",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 27)
        );

        heading.setForeground(TEXT);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);

        card.add(Box.createVerticalStrut(8));

        JLabel subtitle = new JLabel(
                "Access your administration dashboard",
                SwingConstants.CENTER
        );

        subtitle.setFont(MAIN_FONT);
        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(subtitle);

        card.add(Box.createVerticalStrut(30));

        // EMAIL

        addFieldLabel(card, "Admin Email");

        emailField = new JTextField();

        styleTextField(emailField);

        card.add(emailField);

        card.add(Box.createVerticalStrut(20));

        // PASSWORD

        addFieldLabel(card, "Admin Password");

        passwordField = new JPasswordField();

        styleTextField(passwordField);

        card.add(passwordField);

        card.add(Box.createVerticalStrut(12));

        // SHOW PASSWORD

        showPasswordCheckBox = new JCheckBox("Show Password");

        showPasswordCheckBox.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        showPasswordCheckBox.setForeground(MUTED);
        showPasswordCheckBox.setBackground(Color.WHITE);
        showPasswordCheckBox.setFocusPainted(false);
        showPasswordCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        showPasswordCheckBox.addActionListener(e -> {

            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('\u2022');
            }

        });

        card.add(showPasswordCheckBox);

        card.add(Box.createVerticalStrut(25));

        // LOGIN BUTTON

        JButton loginButton = new JButton("Secure Admin Login");

        stylePrimaryButton(loginButton);

        loginButton.addActionListener(e -> loginAdmin());

        card.add(loginButton);

        card.add(Box.createVerticalStrut(12));

        // BACK BUTTON

        JButton backButton = new JButton(
                "← Back to Student Login"
        );

        styleSecondaryButton(backButton);

        backButton.addActionListener(e -> {

            new LoginFrame().setVisible(true);
            dispose();

        });

        card.add(backButton);

        card.add(Box.createVerticalStrut(22));

        // SECURITY MESSAGE

        JLabel securityLabel = new JLabel(
                "  Authorized administrators only",
                SwingConstants.CENTER
        );

        securityLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        securityLabel.setForeground(new Color(22, 163, 74));
        securityLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(securityLabel);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 20, 20, 20);

        background.add(card, gbc);

        return background;
    }

    // FIELD LABEL

    private void addFieldLabel(JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
    }

    // TEXT FIELD DESIGN

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setPreferredSize(new Dimension(340, 43));
        field.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 43
        ));

        field.setBackground(new Color(248, 250, 252));
        field.setForeground(TEXT);

        field.setCaretColor(BLUE);

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1),
                new EmptyBorder(8, 12, 8, 12)
        ));
    }

    // PRIMARY BUTTON

    private void stylePrimaryButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(new Dimension(340, 46));
        button.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 46
        ));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // SECONDARY BUTTON

    private void styleSecondaryButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setBackground(new Color(241, 245, 249));
        button.setForeground(TEXT);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(new Dimension(340, 42));
        button.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 42
        ));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // ADMIN AUTHENTICATION

    private void loginAdmin() {

        String email = emailField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );

        if (email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter admin email and password.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            AuthDAO authDAO = new AuthDAO();

            User admin = authDAO.loginAdmin(email, password);

            if (admin != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Welcome to CampusFix Admin Portal!",
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                new AdminDashboardFrame(admin).setVisible(true);

                dispose();

            } else {

                passwordField.setText("");

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Admin Email or Password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

                passwordField.requestFocusInWindow();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to login. Please check database connection.\n"
                    + ex.getMessage(),
                    "System Error",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();

        } finally {

            password = null;
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception e) {
                e.printStackTrace();
            }

            new AdminLoginFrame().setVisible(true);

        });
    }
}
