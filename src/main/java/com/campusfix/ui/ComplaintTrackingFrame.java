package com.campusfix.ui;

import com.campusfix.dao.StudentComplaintDAO;
import com.campusfix.dao.StudentComplaintDAO.TrackingRecord;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class ComplaintTrackingFrame extends JFrame {

    private final User student;
    private final int complaintId;
    private final StudentComplaintDAO dao;

    private final DefaultTableModel model;
    private final JTable table;

    private JLabel currentStatusLabel;
    private JPanel progressPanel;

    private static final Color NAVY =
            new Color(18, 45, 78);

    private static final Color BLUE =
            new Color(37, 99, 235);

    private static final Color GREEN =
            new Color(22, 163, 74);

    private static final Color ORANGE =
            new Color(234, 88, 12);

    private static final Color BG =
            new Color(244, 247, 251);

    private static final Color BORDER =
            new Color(220, 228, 238);

    public ComplaintTrackingFrame(User student, int complaintId) {

        this.student = student;
        this.complaintId = complaintId;
        this.dao = new StudentComplaintDAO();

        setTitle("CampusFix - Complaint Tracking");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(BG);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // ================= HEADER =================

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BG);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(
                new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );
        headingPanel.setBackground(BG);

        JLabel heading = new JLabel("Complaint Tracking");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Track the progress of your campus complaint."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(100, 116, 139));

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(5));
        headingPanel.add(subtitle);

        JLabel complaintBadge = new JLabel(
                "COMPLAINT #" + complaintId,
                SwingConstants.CENTER
        );
        complaintBadge.setFont(
                new Font("Arial", Font.BOLD, 14)
        );
        complaintBadge.setForeground(BLUE);
        complaintBadge.setOpaque(true);
        complaintBadge.setBackground(new Color(225, 237, 255));
        complaintBadge.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        headerPanel.add(headingPanel, BorderLayout.WEST);
        headerPanel.add(complaintBadge, BorderLayout.EAST);

        // ================= COMPLAINT CARD =================

        JPanel infoCard = new JPanel(new BorderLayout(10, 10));
        infoCard.setBackground(Color.WHITE);
        infoCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel infoHeading = new JLabel("Complaint Information");
        infoHeading.setFont(
                new Font("Arial", Font.BOLD, 18)
        );
        infoHeading.setForeground(NAVY);

        JLabel studentInfo = new JLabel(
                "Student: " + student.getFullName()
                + "    |    Student ID: " + student.getUserId()
        );
        studentInfo.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );
        studentInfo.setForeground(new Color(71, 85, 105));

        currentStatusLabel = new JLabel("Current Status: Loading...");
        currentStatusLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        JPanel infoContent = new JPanel();
        infoContent.setLayout(
                new BoxLayout(infoContent, BoxLayout.Y_AXIS)
        );
        infoContent.setBackground(Color.WHITE);

        infoContent.add(infoHeading);
        infoContent.add(Box.createVerticalStrut(12));
        infoContent.add(studentInfo);
        infoContent.add(Box.createVerticalStrut(12));
        infoContent.add(currentStatusLabel);

        infoCard.add(infoContent, BorderLayout.CENTER);

        // ================= STATUS PROGRESS =================

        JPanel progressCard = new JPanel(new BorderLayout(10, 15));
        progressCard.setBackground(Color.WHITE);
        progressCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(20, 20, 20, 20)
                )
        );

        JLabel progressHeading = new JLabel("Complaint Progress");
        progressHeading.setFont(
                new Font("Arial", Font.BOLD, 18)
        );
        progressHeading.setForeground(NAVY);

        progressPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        progressPanel.setBackground(Color.WHITE);

        progressCard.add(progressHeading, BorderLayout.NORTH);
        progressCard.add(progressPanel, BorderLayout.CENTER);

        // ================= TIMELINE TABLE =================

        JPanel timelineCard = new JPanel(new BorderLayout(10, 10));
        timelineCard.setBackground(Color.WHITE);
        timelineCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createEmptyBorder(15, 15, 15, 15)
                )
        );

        JLabel timelineHeading = new JLabel("Activity Timeline");
        timelineHeading.setFont(
                new Font("Arial", Font.BOLD, 18)
        );
        timelineHeading.setForeground(NAVY);

        String[] columns = {
                "Status / Event",
                "Admin Remarks",
                "Updated By",
                "Date & Time"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        table.getTableHeader().setBackground(
                new Color(230, 237, 247)
        );
        table.getTableHeader().setForeground(NAVY);
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 40)
        );

        table.setGridColor(BORDER);
        table.setShowGrid(true);
        table.setFillsViewportHeight(true);

        // Status column styling
        table.getColumnModel()
                .getColumn(0)
                .setCellRenderer(new StatusRenderer());

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        timelineCard.add(timelineHeading, BorderLayout.NORTH);
        timelineCard.add(scrollPane, BorderLayout.CENTER);

        // ================= BUTTONS =================

        JButton refreshButton = new JButton("Refresh Timeline");
        JButton closeButton = new JButton("Close");

        styleButton(refreshButton, BLUE);
        styleButton(closeButton, ORANGE);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        buttonPanel.setBackground(BG);
        buttonPanel.add(refreshButton);
        buttonPanel.add(closeButton);

        // ================= MAIN LAYOUT =================

        JPanel upperPanel = new JPanel();
        upperPanel.setLayout(
                new BoxLayout(upperPanel, BoxLayout.Y_AXIS)
        );
        upperPanel.setBackground(BG);

        upperPanel.add(headerPanel);
        upperPanel.add(Box.createVerticalStrut(20));
        upperPanel.add(infoCard);
        upperPanel.add(Box.createVerticalStrut(15));
        upperPanel.add(progressCard);

        mainPanel.add(upperPanel, BorderLayout.NORTH);
        mainPanel.add(timelineCard, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        refreshButton.addActionListener(e -> loadTimeline());
        closeButton.addActionListener(e -> dispose());

        loadTimeline();
    }

    // ================= LOAD TIMELINE =================

    private void loadTimeline() {

        model.setRowCount(0);

        List<TrackingRecord> timeline =
                dao.getComplaintTimeline(
                        complaintId,
                        student.getUserId()
                );

        if (timeline == null || timeline.isEmpty()) {

            currentStatusLabel.setText(
                    "Current Status: No tracking information available"
            );

            currentStatusLabel.setForeground(ORANGE);

            progressPanel.removeAll();
            progressPanel.revalidate();
            progressPanel.repaint();

            JOptionPane.showMessageDialog(
                    this,
                    "No timeline found, or this complaint "
                    + "does not belong to your account.",
                    "Tracking Information",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        String currentStatus = "PENDING";

        boolean hasInProgress = false;
        boolean hasResolved = false;

        for (TrackingRecord record : timeline) {

            String status = record.getStatus();

            model.addRow(new Object[] {
                    status,
                    record.getRemarks() == null
                            || record.getRemarks().isBlank()
                            ? "No remarks"
                            : record.getRemarks(),
                    record.getUpdatedBy(),
                    record.getCreatedAt()
            });

            if ("IN_PROGRESS".equalsIgnoreCase(status)) {
                hasInProgress = true;
                currentStatus = "IN_PROGRESS";
            }

            if ("RESOLVED".equalsIgnoreCase(status)) {
                hasResolved = true;
                currentStatus = "RESOLVED";
            }
        }

        updateCurrentStatus(currentStatus);
        updateProgress(currentStatus);

        table.repaint();
    }

    // ================= CURRENT STATUS =================

    private void updateCurrentStatus(String status) {

        String displayStatus;

        switch (status) {

            case "IN_PROGRESS":
                displayStatus = "IN PROGRESS";
                currentStatusLabel.setForeground(BLUE);
                break;

            case "RESOLVED":
                displayStatus = "RESOLVED";
                currentStatusLabel.setForeground(GREEN);
                break;

            default:
                displayStatus = "PENDING";
                currentStatusLabel.setForeground(ORANGE);
        }

        currentStatusLabel.setText(
                "Current Status: " + displayStatus
        );
    }

    // ================= PROGRESS UI =================

    private void updateProgress(String status) {

        progressPanel.removeAll();

        int completedSteps = 1;

        if ("IN_PROGRESS".equals(status)) {
            completedSteps = 2;
        }

        if ("RESOLVED".equals(status)) {
            completedSteps = 3;
        }

        progressPanel.add(
                createStep("1", "Submitted",
                        completedSteps >= 1)
        );

        progressPanel.add(
                createStep("2", "In Progress",
                        completedSteps >= 2)
        );

        progressPanel.add(
                createStep("3", "Resolved",
                        completedSteps >= 3)
        );

        progressPanel.revalidate();
        progressPanel.repaint();
    }

    private JPanel createStep(
            String number,
            String title,
            boolean completed) {

        JPanel step = new JPanel(new BorderLayout(5, 5));
        step.setBackground(Color.WHITE);
        step.setBorder(
                BorderFactory.createEmptyBorder(10, 5, 10, 5)
        );

        JLabel circle = new JLabel(
                completed ? "✓" : number,
                SwingConstants.CENTER
        );

        circle.setFont(
                new Font("Arial", Font.BOLD, 20)
        );
        circle.setOpaque(true);
        circle.setForeground(Color.WHITE);
        circle.setBackground(completed ? GREEN : new Color(180, 190, 205));
        circle.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JLabel stepTitle = new JLabel(
                title,
                SwingConstants.CENTER
        );
        stepTitle.setFont(
                new Font("Arial", Font.BOLD, 14)
        );
        stepTitle.setForeground(
                completed ? NAVY : new Color(120, 130, 145)
        );

        step.add(circle, BorderLayout.CENTER);
        step.add(stepTitle, BorderLayout.SOUTH);

        return step;
    }

    // ================= BUTTON STYLE =================

    private void styleButton(JButton button, Color color) {

        button.setFont(
                new Font("Arial", Font.BOLD, 13)
        );
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );
    }

    // ================= STATUS RENDERER =================

    private static class StatusRenderer
            extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column) {

            Component component =
                    super.getTableCellRendererComponent(
                            table,
                            value,
                            isSelected,
                            hasFocus,
                            row,
                            column
                    );

            setHorizontalAlignment(SwingConstants.CENTER);
            setFont(new Font("Arial", Font.BOLD, 12));

            if (!isSelected) {

                String status = value == null
                        ? ""
                        : value.toString().toUpperCase();

                switch (status) {

                    case "RESOLVED":
                        component.setBackground(
                                new Color(220, 252, 231)
                        );
                        component.setForeground(
                                new Color(22, 101, 52)
                        );
                        break;

                    case "IN_PROGRESS":
                        component.setBackground(
                                new Color(219, 234, 254)
                        );
                        component.setForeground(
                                new Color(29, 78, 216)
                        );
                        break;

                    case "PENDING":
                        component.setBackground(
                                new Color(254, 243, 199)
                        );
                        component.setForeground(
                                new Color(146, 64, 14)
                        );
                        break;

                    case "SUBMITTED":
                        component.setBackground(
                                new Color(237, 233, 254)
                        );
                        component.setForeground(
                                new Color(109, 40, 217)
                        );
                        break;

                    default:
                        component.setBackground(Color.WHITE);
                        component.setForeground(Color.BLACK);
                }

            } else {

                component.setBackground(
                        table.getSelectionBackground()
                );
                component.setForeground(
                        table.getSelectionForeground()
                );
            }

            return component;
        }
    }

    // ================= MAIN TEST =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            User demoStudent = new User(
                    7,
                    "sameer",
                    "sameer@gmail.com",
                    "STUDENT"
            );

            new ComplaintTrackingFrame(
                    demoStudent,
                    8
            ).setVisible(true);
        });
    }
}