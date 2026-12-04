
package com.campusfix.ui;

import com.campusfix.dao.ComplaintDetailsDAO;
import com.campusfix.model.ComplaintDetails;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class ComplaintDetailsFrame extends JFrame {

    private final int complaintId;
    private final ComplaintDetailsDAO dao =
            new ComplaintDetailsDAO();

    private JTextArea detailsArea;

    public ComplaintDetailsFrame(int complaintId) {

        this.complaintId = complaintId;

        setTitle("CampusFix - Complaint Details");
        setSize(650, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        createUI();
        loadDetails();
    }

    private void createUI() {

        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "COMPLETE COMPLAINT DETAILS",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(
                15, 10, 15, 10
        ));

        add(heading, BorderLayout.NORTH);

        detailsArea = new JTextArea();
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        JButton closeButton = new JButton("Close");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);

        add(buttonPanel, BorderLayout.SOUTH);

        refreshButton.addActionListener(e -> loadDetails());
        closeButton.addActionListener(e -> dispose());
    }

    private void loadDetails() {

        try {

            ComplaintDetails details =
                    dao.getComplaintDetails(complaintId);

            if (details == null) {

                detailsArea.setText(
                        "Complaint not found!\n" +
                        "Complaint ID: " + complaintId
                );

                return;
            }

            String output =
                    "========================================\n" +
                    "          CAMPUSFIX COMPLAINT\n" +
                    "========================================\n\n" +

                    "COMPLAINT INFORMATION\n" +
                    "----------------------------------------\n" +
                    "Complaint ID : " + details.getComplaintId() + "\n" +
                    "Title        : " + details.getTitle() + "\n" +
                    "Category     : " + details.getCategory() + "\n" +
                    "Location     : " + details.getLocation() + "\n" +
                    "Status       : " + details.getStatus() + "\n\n" +

                    "STUDENT INFORMATION\n" +
                    "----------------------------------------\n" +
                    "Student ID   : " + details.getStudentId() + "\n" +
                    "Student Name : " + details.getStudentName() + "\n" +
                    "Email        : " + details.getStudentEmail() + "\n\n" +

                    "COMPLAINT DESCRIPTION\n" +
                    "----------------------------------------\n" +
                    details.getDescription() + "\n\n" +

                    "DATE INFORMATION\n" +
                    "----------------------------------------\n" +
                    "Submitted At : " + details.getCreatedAt() + "\n" +
                    "Updated At   : " + details.getUpdatedAt() + "\n\n" +

                    "========================================";

            detailsArea.setText(output);
            detailsArea.setCaretPosition(0);

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load complaint details:\n"
                            + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new ComplaintDetailsFrame(1).setVisible(true);
        });
    }
}
