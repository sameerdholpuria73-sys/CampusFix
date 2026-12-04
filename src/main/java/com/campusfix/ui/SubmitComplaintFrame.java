
package com.campusfix.ui;

import com.campusfix.dao.ComplaintDAO;
import com.campusfix.model.Complaint;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import javax.swing.plaf.basic.BasicButtonUI;

public class SubmitComplaintFrame extends JFrame {

    private final User user;

    private JTextField titleField;
    private JTextField locationField;
    private JComboBox<String> categoryBox;
    private JTextArea descriptionArea;

    private static final Color NAVY =
            new Color(16, 43, 78);

    private static final Color NAVY_LIGHT =
            new Color(29, 61, 103);

    private static final Color BLUE =
            new Color(37, 99, 235);

    private static final Color BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT =
            new Color(30, 41, 59);

    private static final Color MUTED =
            new Color(100, 116, 139);

    private static final Color BORDER =
            new Color(203, 213, 225);

    public SubmitComplaintFrame(User user) {

        this.user = user;

        setTitle("CampusFix | Submit Complaint");
        setSize(1100, 780);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(createBrandPanel(), BorderLayout.WEST);
        add(createComplaintPanel(), BorderLayout.CENTER);
    }

    // ================= BRAND SIDEBAR =================

    private JPanel createBrandPanel() {

        JPanel panel = new JPanel();

        panel.setBackground(NAVY);
        panel.setPreferredSize(new Dimension(340, 700));

        panel.setBorder(
                new EmptyBorder(40, 30, 35, 30)
        );

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        JLabel logo = new JLabel("CampusFix");

        logo.setFont(
                new Font("Segoe UI", Font.BOLD, 32)
        );

        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel portal = new JLabel("STUDENT PORTAL");

        portal.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        portal.setForeground(
                new Color(180, 200, 225)
        );

        portal.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(logo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(portal);

        panel.add(Box.createVerticalGlue());

        JLabel heading = new JLabel(
                "<html>Report a<br>Campus Issue</html>"
        );

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 36)
        );

        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html>Facing a problem on campus?<br><br>"
                + "Submit your complaint with the<br>"
                + "correct details and our administration<br>"
                + "will review your request.</html>"
        );

        description.setFont(
                new Font("Segoe UI", Font.PLAIN, 16)
        );

        description.setForeground(
                new Color(210, 222, 240)
        );

        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(20));
        panel.add(description);

        panel.add(Box.createVerticalStrut(35));

        JPanel steps = new JPanel();
        steps.setOpaque(false);
        steps.setLayout(
                new BoxLayout(steps, BoxLayout.Y_AXIS)
        );
        steps.setAlignmentX(Component.LEFT_ALIGNMENT);

        addBrandStep(steps, "01", "Submit your complaint");
        addBrandStep(steps, "02", "Admin reviews the issue");
        addBrandStep(steps, "03", "Track resolution status");

        panel.add(steps);

        panel.add(Box.createVerticalGlue());

        JLabel footer = new JLabel(
                "Logged in as: " + user.getFullName()
        );

        footer.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        footer.setForeground(
                new Color(180, 200, 225)
        );

        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(footer);

        return panel;
    }

    private void addBrandStep(
            JPanel panel, String number, String text) {

        JPanel row = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 10, 8
        ));

        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel numberLabel = new JLabel(number);

        numberLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        numberLabel.setForeground(
                new Color(147, 197, 253)
        );

        JLabel textLabel = new JLabel(text);

        textLabel.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        textLabel.setForeground(Color.WHITE);

        row.add(numberLabel);
        row.add(textLabel);

        panel.add(row);
    }

    // ================= FORM PANEL =================

    private JPanel createComplaintPanel() {

        JPanel outer = new JPanel(new GridBagLayout());

        outer.setBackground(BACKGROUND);
        outer.setBorder(
                new EmptyBorder(25, 25, 25, 25)
        );

        JPanel form = new JPanel();

        form.setBackground(Color.WHITE);
        form.setBorder(
                new EmptyBorder(30, 35, 30, 35)
        );

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS)
        );

        form.setPreferredSize(
                new Dimension(560, 680)
        );

        form.setMaximumSize(
                new Dimension(650, 850)
        );

        // Heading

        JLabel heading = new JLabel(
                "Submit New Complaint"
        );

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 27)
        );

        heading.setForeground(TEXT);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel(
                "Provide the details of your campus issue."
        );

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        subtitle.setForeground(MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        form.add(heading);
        form.add(Box.createVerticalStrut(7));
        form.add(subtitle);
        form.add(Box.createVerticalStrut(25));

        // Complaint Title

        addLabel(form, "Complaint Title");

        titleField = new JTextField();

        styleTextField(titleField);

        titleField.setToolTipText(
                "Enter a short title for your complaint"
        );

        form.add(titleField);
        form.add(Box.createVerticalStrut(18));

        // Category

        addLabel(form, "Complaint Category");

        categoryBox = new JComboBox<>(new String[] {
                "Electrical",
                "Water Supply",
                "Cleanliness",
                "Internet / WiFi",
                "Classroom",
                "Furniture",
                "Other"
        });

        styleComboBox(categoryBox);

        form.add(categoryBox);
        form.add(Box.createVerticalStrut(18));

        // Location

        addLabel(form, "Location");

        locationField = new JTextField();

        styleTextField(locationField);

        locationField.setToolTipText(
                "Example: Library, Room 101, Computer Lab"
        );

        form.add(locationField);
        form.add(Box.createVerticalStrut(18));

        // Description

        addLabel(form, "Problem Description");

        descriptionArea = new JTextArea(6, 25);

        descriptionArea.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        descriptionArea.setForeground(TEXT);
        descriptionArea.setBackground(Color.WHITE);

        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        descriptionArea.setBorder(
                new EmptyBorder(12, 12, 12, 12)
        );

        JScrollPane descriptionScroll =
                new JScrollPane(descriptionArea);

        descriptionScroll.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        descriptionScroll.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        descriptionScroll.setPreferredSize(
                new Dimension(450, 145)
        );

        descriptionScroll.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 145)
        );

        form.add(descriptionScroll);
        form.add(Box.createVerticalStrut(25));

        // Submit Button

        JButton submitButton =
                new JButton("Submit Complaint");

        styleButton(
                submitButton,
                BLUE,
                Color.WHITE
        );

        submitButton.addActionListener(
                e -> submitComplaint()
        );

        form.add(submitButton);
        form.add(Box.createVerticalStrut(12));

        // Clear and Close buttons

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 2, 12, 0)
        );

        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JButton clearButton = new JButton("Clear Form");

        styleButton(
                clearButton,
                new Color(241, 245, 249),
                TEXT
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        JButton closeButton = new JButton("Close");

        styleButton(
                closeButton,
                new Color(241, 245, 249),
                TEXT
        );

        closeButton.addActionListener(
                e -> dispose()
        );

        buttonPanel.add(clearButton);
        buttonPanel.add(closeButton);

        buttonPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        form.add(buttonPanel);

        // Center form inside scrollable area

        JPanel wrapper = new JPanel(new GridBagLayout());

        wrapper.setBackground(BACKGROUND);
        wrapper.add(form);

        JScrollPane scrollPane = new JScrollPane(wrapper);

        scrollPane.setBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        outer.add(
                scrollPane,
                new GridBagConstraints()
        );

        return outer;
    }

    // ================= LABEL DESIGN =================

    private void addLabel(
            JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        label.setForeground(TEXT);

        label.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
    }

    // ================= TEXT FIELD DESIGN =================

    private void styleTextField(
            JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        field.setForeground(TEXT);
        field.setBackground(Color.WHITE);

        field.setCaretColor(BLUE);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(10, 12, 10, 12)
                )
        );

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        field.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );
    }

    // ================= COMBO BOX DESIGN =================

    private void styleComboBox(
            JComboBox<String> comboBox) {

        comboBox.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        comboBox.setForeground(TEXT);
        comboBox.setBackground(Color.WHITE);

        comboBox.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        comboBox.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );
    }

    // ================= BUTTON DESIGN =================


private void styleButton(
        JButton button,
        Color background,
        Color foreground) {

    // Use consistent Swing button rendering
    button.setUI(new BasicButtonUI());

    button.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
    );

    button.setForeground(foreground);
    button.setBackground(background);

    button.setOpaque(true);
    button.setContentAreaFilled(true);
    button.setBorderPainted(false);
    button.setFocusPainted(false);

    button.setBorder(
            new EmptyBorder(12, 15, 12, 15)
    );

    button.setCursor(
            Cursor.getPredefinedCursor(
                    Cursor.HAND_CURSOR
            )
    );

    button.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 48)
    );

    button.setAlignmentX(
            Component.LEFT_ALIGNMENT
    );
}


    // ================= SUBMIT COMPLAINT =================

    private void submitComplaint() {

        String title =
                titleField.getText().trim();

        String category =
                (String) categoryBox.getSelectedItem();

        String location =
                locationField.getText().trim();

        String description =
                descriptionArea.getText().trim();

        // Empty field validation

        if (title.isEmpty()
                || location.isEmpty()
                || description.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Length validation

        if (title.length() > 150
                || location.length() > 150) {

            JOptionPane.showMessageDialog(
                    this,
                    "Title and location must not exceed 150 characters.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (description.length() < 10) {

            JOptionPane.showMessageDialog(
                    this,
                    "Description must contain at least 10 characters.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // Create complaint object

        Complaint complaint = new Complaint(
                user.getUserId(),
                title,
                category,
                location,
                description
        );

        try {

            ComplaintDAO dao = new ComplaintDAO();

            int complaintId =
                    dao.submitComplaint(complaint);

            if (complaintId > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Complaint submitted successfully!\n\n"
                        + "Complaint ID: " + complaintId
                        + "\nStatus: PENDING",
                        "Submission Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Complaint could not be submitted.",
                        "Submission Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage(),
                    "Submission Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= CLEAR FORM =================

    private void clearFields() {

        titleField.setText("");
        locationField.setText("");

        categoryBox.setSelectedIndex(0);

        descriptionArea.setText("");

        titleField.requestFocusInWindow();
    }
}
