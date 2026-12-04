
package com.campusfix.ui;

import com.campusfix.dao.AuthDAO;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;

    private static final Color NAVY =
            new Color(16, 43, 78);

    private static final Color BLUE =
            new Color(37, 99, 235);

    private static final Color BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT =
            new Color(30, 41, 59);

    private static final Color MUTED =
            new Color(100, 116, 139);

    public LoginFrame() {

        setTitle("CampusFix | Student Login");
        setSize(1050, 720);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(1, 2));

        add(createBrandPanel());
        add(createLoginPanel());
    }

    // ================= BRAND PANEL =================

    private JPanel createBrandPanel() {

        JPanel panel = new JPanel();
        panel.setBackground(NAVY);
        panel.setBorder(new EmptyBorder(45, 40, 45, 40));

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CampusFix");

        logo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "COLLEGE COMPLAINT MANAGEMENT SYSTEM");

        subtitle.setFont(
                new Font("Segoe UI", Font.BOLD, 11));

        subtitle.setForeground(new Color(180, 200, 225));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(logo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitle);

        panel.add(Box.createVerticalGlue());

        JLabel heading = new JLabel(
                "<html>Welcome to<br>CampusFix!</html>");

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 36));

        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Report campus problems.<br>"
                + "Track complaint progress.<br>"
                + "Stay connected with your college.</html>");

        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 17));

        description.setForeground(
                new Color(210, 222, 240));

        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(20));
        panel.add(description);

        panel.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
                "A smarter way to manage campus issues.");

        footer.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        footer.setForeground(
                new Color(180, 200, 225));

        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(footer);

        return panel;
    }

    // ================= LOGIN PANEL =================

    private JPanel createLoginPanel() {

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(BACKGROUND);
        outer.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(35, 35, 35, 35));

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS));

        form.setPreferredSize(new Dimension(420, 560));

        JLabel heading = new JLabel("Student Login");

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 27));

        heading.setForeground(TEXT);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "Enter your account details to continue.");

        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 13));

        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(heading);
        form.add(Box.createVerticalStrut(8));
        form.add(description);
        form.add(Box.createVerticalStrut(20));

        // Email
        addLabel(form, "Email Address");

        emailField = new JTextField();
        styleTextField(emailField);

        form.add(emailField);
        form.add(Box.createVerticalStrut(14));

        // Password
        addLabel(form, "Password");

        passwordField = new JPasswordField();
        styleTextField(passwordField);

        form.add(passwordField);
        form.add(Box.createVerticalStrut(10));

        // Show password
        JCheckBox showPassword =
                new JCheckBox("Show Password");

        showPassword.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        showPassword.setBackground(Color.WHITE);
        showPassword.setForeground(MUTED);
        showPassword.setFocusPainted(false);

        showPassword.addActionListener(e -> {
            passwordField.setEchoChar(
                    showPassword.isSelected()
                            ? (char) 0
                            : '\u2022'
            );
        });

        form.add(showPassword);
        form.add(Box.createVerticalStrut(14));

        // Login button
        JButton loginButton = new JButton("Login to Account");

        styleButton(loginButton, BLUE);

        loginButton.addActionListener(e -> loginStudent());

        form.add(loginButton);
        form.add(Box.createVerticalStrut(12));

        // Clear button
        JButton clearButton = new JButton("Clear Fields");

        styleOutlineButton(clearButton);

        clearButton.addActionListener(e -> clearFields());

        form.add(clearButton);
        form.add(Box.createVerticalStrut(14));

        // Registration
        JPanel registerPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 4, 0));

        registerPanel.setBackground(Color.WHITE);

        JLabel registerText = new JLabel(
                "Don't have an account?");

        registerText.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        registerText.setForeground(MUTED);

        JButton registerButton =
                new JButton("Create Account");

        styleLinkButton(registerButton);

        registerButton.addActionListener(e -> {
            new RegistrationFrame().setVisible(true);
            dispose();
        });

        registerPanel.add(registerText);
        registerPanel.add(registerButton);

        form.add(registerPanel);
        form.add(Box.createVerticalStrut(12));

        // Admin navigation
        JButton adminButton =
                new JButton("Admin Login");

        styleOutlineButton(adminButton);

        adminButton.addActionListener(e -> {
            new AdminLoginFrame().setVisible(true);
            dispose();
        });

        form.add(adminButton);

        outer.add(form);

        // Enter key triggers login
        getRootPane().setDefaultButton(loginButton);

        return outer;
    }

    // ================= FIELD DESIGN =================

    private void addLabel(JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13));

        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
    }

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(203, 213, 225)),
                        new EmptyBorder(11, 12, 11, 12)
                ));

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // ================= BUTTON DESIGN =================

private void styleButton(JButton button, Color color) {

    button.setFont(
            new Font("Segoe UI", Font.BOLD, 14));

    button.setForeground(Color.WHITE);
    button.setBackground(color);

    button.setOpaque(true);
    button.setContentAreaFilled(true);
    button.setBorderPainted(false);
    button.setFocusPainted(false);

    button.setBorder(
            new EmptyBorder(13, 15, 13, 15));

    button.setCursor(
            Cursor.getPredefinedCursor(
                    Cursor.HAND_CURSOR));

    button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 48));

    button.setAlignmentX(Component.LEFT_ALIGNMENT);
}

    private void styleOutlineButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 13));

        button.setForeground(BLUE);
        button.setBackground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(203, 213, 225)),
                        new EmptyBorder(10, 12, 10, 12)
                ));

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR));

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 44));

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleLinkButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 12));

        button.setForeground(BLUE);
        button.setBackground(Color.WHITE);

        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR));
    }

    // ================= STUDENT AUTHENTICATION =================

    private void loginStudent() {

        String email = emailField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter email and password.",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            AuthDAO authDAO = new AuthDAO();

            User user = authDAO.loginStudent(
                    email, password);

            if (user != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Welcome, " + user.getFullName(),
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                new StudentDashboardFrame(user)
                        .setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid email or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {

        emailField.setText("");
        passwordField.setText("");
        emailField.requestFocusInWindow();
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }

            new LoginFrame().setVisible(true);
        });
    }
}
