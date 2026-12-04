package com.campusfix;

import javax.swing.*;
import java.awt.*;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create main application window
            JFrame frame = new JFrame("CampusFix");

            frame.setSize(950, 650);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(true);

            // Main background
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.setBackground(new Color(245, 247, 250));

            // Header
            JPanel header = new JPanel(new BorderLayout());
            header.setBackground(new Color(30, 64, 110));
            header.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
            );

            JLabel logo = new JLabel("CampusFix");
            logo.setFont(new Font("Arial", Font.BOLD, 28));
            logo.setForeground(Color.WHITE);

            JLabel tagline = new JLabel("College Complaint System");
            tagline.setFont(new Font("Arial", Font.PLAIN, 14));
            tagline.setForeground(Color.WHITE);

            header.add(logo, BorderLayout.WEST);
            header.add(tagline, BorderLayout.EAST);

            // Center content
            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(
                new BoxLayout(centerPanel, BoxLayout.Y_AXIS)
            );
            centerPanel.setBackground(new Color(245, 247, 250));

            JLabel welcome = new JLabel("Welcome to CampusFix!");
            welcome.setFont(new Font("Arial", Font.BOLD, 34));
            welcome.setForeground(new Color(30, 64, 110));
            welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel description = new JLabel(
                "Report college problems. Track complaints. Get solutions."
            );
            description.setFont(new Font("Arial", Font.PLAIN, 16));
            description.setForeground(Color.DARK_GRAY);
            description.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton startButton = new JButton("Get Started");
            startButton.setFont(
                new Font("Arial", Font.BOLD, 16)
            );
            startButton.setBackground(new Color(37, 99, 235));
            startButton.setForeground(Color.WHITE);
            startButton.setFocusPainted(false);
            startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            startButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
            );

            startButton.addActionListener(e ->
                JOptionPane.showMessageDialog(
                    frame,
                    "Student and Admin Login will be added in the next stage!",
                    "CampusFix",
                    JOptionPane.INFORMATION_MESSAGE
                )
            );

            JLabel footer = new JLabel(
                "A Smart Solution for College Issues"
            );
            footer.setFont(new Font("Arial", Font.ITALIC, 13));
            footer.setForeground(Color.GRAY);
            footer.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Add spacing and components
            centerPanel.add(Box.createVerticalGlue());
            centerPanel.add(welcome);
            centerPanel.add(Box.createVerticalStrut(18));
            centerPanel.add(description);
            centerPanel.add(Box.createVerticalStrut(35));
            centerPanel.add(startButton);
            centerPanel.add(Box.createVerticalStrut(35));
            centerPanel.add(footer);
            centerPanel.add(Box.createVerticalGlue());

            // Add header and center panel
            mainPanel.add(header, BorderLayout.NORTH);
            mainPanel.add(centerPanel, BorderLayout.CENTER);

            // Display window
            frame.setContentPane(mainPanel);
            frame.setVisible(true);
        });
    }
}
