
package com.campusfix.ui;

import com.campusfix.dao.UserDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegistrationFrame extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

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

    public RegistrationFrame() {

        setTitle("CampusFix | Student Registration");
        setSize(1050, 750);
        setMinimumSize(new Dimension(900, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(1, 2));

        add(createBrandPanel());
        add(createRegistrationPanel());
    }

    // ================= BRAND PANEL =================

    private JPanel createBrandPanel() {

        JPanel panel = new JPanel();
        panel.setBackground(NAVY);
        panel.setBorder(new EmptyBorder(45, 40, 45, 40));

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("CampusFix");

        logo.setFont(
                new Font("Segoe UI", Font.BOLD, 34));

        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "COLLEGE COMPLAINT MANAGEMENT SYSTEM");

        subtitle.setFont(
                new Font("Segoe UI", Font.BOLD, 11));

        subtitle.setForeground(
                new Color(180, 200, 225));

        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(logo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitle);

        panel.add(Box.createVerticalGlue());

        JLabel heading = new JLabel(
                "<html>Join CampusFix<br>Today!</html>");

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 36));

        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Create your student account.<br>"
                + "Report college problems easily.<br>"
                + "Track every complaint in one place.</html>");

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
                "Your campus. Your voice. Your CampusFix.");

        footer.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        footer.setForeground(
                new Color(180, 200, 225));

        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(footer);

        return panel;
    }

    // ================= REGISTRATION PANEL =================

    private JPanel createRegistrationPanel() {

        JPanel outer = new JPanel(new GridBagLayout());

        outer.setBackground(BACKGROUND);
        outer.setBorder(new EmptyBorder(20, 25, 20, 25));

        JPanel form = new JPanel();

        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(30, 35, 30, 35));

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS));

        form.setPreferredSize(
                new Dimension(430, 610));

        // Heading

        JLabel heading = new JLabel(
                "Create Account");

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 27));

        heading.setForeground(TEXT);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "Register to get started with CampusFix.");

        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 13));

        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(heading);
        form.add(Box.createVerticalStrut(7));
        form.add(description);
        form.add(Box.createVerticalStrut(22));

        // Full Name

        addLabel(form, "Full Name");

        nameField = new JTextField();
        styleTextField(nameField);

        form.add(nameField);
        form.add(Box.createVerticalStrut(13));

        // Email

        addLabel(form, "Email Address");

        emailField = new JTextField();
        styleTextField(emailField);

        form.add(emailField);
        form.add(Box.createVerticalStrut(13));

        // Password

        addLabel(form, "Password");

        passwordField = new JPasswordField();
        styleTextField(passwordField);

        form.add(passwordField);
        form.add(Box.createVerticalStrut(13));

        // Confirm Password

        addLabel(form, "Confirm Password");

        confirmPasswordField = new JPasswordField();
        styleTextField(confirmPasswordField);

        form.add(confirmPasswordField);
        form.add(Box.createVerticalStrut(10));

        // Show Password

        JCheckBox showPassword =
                new JCheckBox("Show Password");

        showPassword.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        showPassword.setForeground(MUTED);
        showPassword.setBackground(Color.WHITE);
        showPassword.setFocusPainted(false);

        showPassword.addActionListener(e -> {

            char echo = showPassword.isSelected()
                    ? (char) 0
                    : '\u2022';

            passwordField.setEchoChar(echo);
            confirmPasswordField.setEchoChar(echo);
        });

        form.add(showPassword);
        form.add(Box.createVerticalStrut(18));

        // Create Account

        JButton registerButton =
                new JButton("Create Account");

        stylePrimaryButton(registerButton);

        registerButton.addActionListener(
                e -> registerStudent());

        form.add(registerButton);
        form.add(Box.createVerticalStrut(10));

        // Clear Fields

        JButton clearButton =
                new JButton("Clear Fields");

        styleOutlineButton(clearButton);

        clearButton.addActionListener(
                e -> clearFields());

        form.add(clearButton);
        form.add(Box.createVerticalStrut(15));

        // Back to Login

        JPanel loginPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 4, 0));

        loginPanel.setBackground(Color.WHITE);

        JLabel loginText = new JLabel(
                "Already have an account?");

        loginText.setFont(
                new Font("Segoe UI", Font.PLAIN, 12));

        loginText.setForeground(MUTED);

        JButton loginButton =
                new JButton("Back to Login");

        styleLinkButton(loginButton);

        loginButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        loginPanel.add(loginText);
        loginPanel.add(loginButton);

        form.add(loginPanel);

        outer.add(form);

        // Enter key submits registration
        getRootPane().setDefaultButton(registerButton);

        return outer;
    }

    // ================= LABEL DESIGN =================

    private void addLabel(JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13));

        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(7));
    }

    // ================= TEXT FIELD DESIGN =================

    private void styleTextField(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(203, 213, 225)),
                        new EmptyBorder(10, 12, 10, 12)
                ));

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 43));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    // ================= BUTTON DESIGN =================

    private void stylePrimaryButton(JButton button) {

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(12, 15, 12, 15));

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR));

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 47));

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
                new Dimension(Integer.MAX_VALUE, 43));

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

    // ================= REGISTRATION LOGIC =================

    private void registerStudent() {

        String name = nameField.getText().trim();

        String email = emailField.getText().trim();

        String password =
                new String(passwordField.getPassword());

        String confirmPassword =
                new String(confirmPasswordField.getPassword());

        if (name.isEmpty()
                || email.isEmpty()
                || password.isEmpty()
                || confirmPassword.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (!password.equals(confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        try {

            UserDAO userDAO = new UserDAO();

            boolean registered =
                    userDAO.registerStudent(
                            name,
                            email,
                            password
                    );

            if (registered) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student registered successfully!",
                        "Registration Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearFields();
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= CLEAR FIELDS =================

    private void clearFields() {

        nameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        confirmPasswordField.setText("");

        nameField.requestFocusInWindow();
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }

            new RegistrationFrame().setVisible(true);
        });
    }
}
