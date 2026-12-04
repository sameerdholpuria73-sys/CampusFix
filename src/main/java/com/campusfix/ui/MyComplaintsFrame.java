
package com.campusfix.ui;

import com.campusfix.dao.ComplaintDAO;
import com.campusfix.model.Complaint;
import com.campusfix.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.util.List;
import java.util.regex.Pattern;

public class MyComplaintsFrame extends JFrame {

    private final User user;
    private final ComplaintDAO dao;

    private DefaultTableModel model;
    private JTable table;
    private TableRowSorter<DefaultTableModel> sorter;

    private JTextField searchField;

    private JLabel totalValue;
    private JLabel pendingValue;
    private JLabel progressValue;
    private JLabel resolvedValue;
    private JLabel resultLabel;

    private static final Color NAVY =
            new Color(16, 43, 78);

    private static final Color BLUE =
            new Color(37, 99, 235);

    private static final Color GREEN =
            new Color(22, 163, 74);

    private static final Color PURPLE =
            new Color(124, 58, 237);

    private static final Color ORANGE =
            new Color(217, 119, 6);

    private static final Color BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT =
            new Color(30, 41, 59);

    private static final Color MUTED =
            new Color(100, 116, 139);

    private static final Color BORDER =
            new Color(226, 232, 240);

    public MyComplaintsFrame(User user) {

        this.user = user;
        this.dao = new ComplaintDAO();

        setTitle("CampusFix | My Complaints");
        setSize(1250, 800);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        add(createMainPanel(), BorderLayout.CENTER);

        loadComplaints();
    }

    // ================= MAIN PANEL =================

    private JPanel createMainPanel() {

        JPanel main = new JPanel(new BorderLayout(0, 18));

        main.setBackground(BACKGROUND);

        main.setBorder(
                new EmptyBorder(25, 30, 25, 30)
        );

        main.add(createTopPanel(), BorderLayout.NORTH);
        main.add(createTablePanel(), BorderLayout.CENTER);
        main.add(createButtonPanel(), BorderLayout.SOUTH);

        return main;
    }

    // ================= HEADER + SUMMARY =================

    private JPanel createTopPanel() {

        JPanel top = new JPanel();

        top.setBackground(BACKGROUND);

        top.setLayout(
                new BoxLayout(top, BoxLayout.Y_AXIS)
        );

        // Header

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(BACKGROUND);

        JLabel heading = new JLabel("My Complaints");

        heading.setFont(
                new Font("Segoe UI", Font.BOLD, 30)
        );

        heading.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage, search and track your submitted campus issues."
        );

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitle.setForeground(MUTED);

        JPanel headingPanel = new JPanel();

        headingPanel.setOpaque(false);

        headingPanel.setLayout(
                new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(5));
        headingPanel.add(subtitle);

        JButton refreshButton =
                createButton("Refresh Data", BLUE);

        refreshButton.addActionListener(
                e -> loadComplaints()
        );

        header.add(headingPanel, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);

        top.add(header);
        top.add(Box.createVerticalStrut(22));

        // Summary cards

        JPanel summary = new JPanel(
                new GridLayout(1, 4, 15, 0)
        );

        summary.setBackground(BACKGROUND);

        summary.add(createSummaryCard(
                "TOTAL COMPLAINTS",
                "0",
                BLUE,
                new Color(239, 246, 255)
        ));

        summary.add(createSummaryCard(
                "PENDING",
                "0",
                ORANGE,
                new Color(255, 247, 237)
        ));

        summary.add(createSummaryCard(
                "IN PROGRESS",
                "0",
                PURPLE,
                new Color(245, 243, 255)
        ));

        summary.add(createSummaryCard(
                "RESOLVED",
                "0",
                GREEN,
                new Color(240, 253, 244)
        ));

        top.add(summary);
        top.add(Box.createVerticalStrut(20));

        // Search panel

        JPanel searchContainer = new JPanel(
                new BorderLayout(10, 8)
        );

        searchContainer.setBackground(Color.WHITE);

        searchContainer.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(15, 18, 15, 18)
                )
        );

        JLabel searchTitle = new JLabel(
                "Search Your Complaints"
        );

        searchTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );

        searchTitle.setForeground(TEXT);

        searchField = new JTextField();

        searchField.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        searchField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(203, 213, 225)),
                        new EmptyBorder(10, 12, 10, 12)
                )
        );

        searchField.setToolTipText(
                "Search by ID, title, category, location or status"
        );

        searchContainer.add(
                searchTitle,
                BorderLayout.NORTH
        );

        searchContainer.add(
                searchField,
                BorderLayout.CENTER
        );

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

                    private void applySearch() {

                        String query =
                                searchField.getText().trim();

                        if (query.isEmpty()) {

                            sorter.setRowFilter(null);

                        } else {

                            sorter.setRowFilter(
                                    RowFilter.regexFilter(
                                            "(?i)" +
                                            Pattern.quote(query)
                                    )
                            );
                        }

                        updateResultCount();
                    }

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        applySearch();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        applySearch();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        applySearch();
                    }
                }
        );

        top.add(searchContainer);

        return top;
    }

    // ================= SUMMARY CARD =================

    private JPanel createSummaryCard(
            String heading,
            String initialValue,
            Color accent,
            Color lightBackground) {

        JPanel card = new JPanel(new BorderLayout(8, 8));

        card.setBackground(Color.WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 5, 0, 0, accent),
                        new EmptyBorder(15, 16, 15, 16)
                )
        );

        JLabel title = new JLabel(heading);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );

        title.setForeground(MUTED);

        JLabel value = new JLabel(initialValue);

        value.setFont(
                new Font("Segoe UI", Font.BOLD, 29)
        );

        value.setForeground(accent);

        JPanel valueBackground = new JPanel(
                new BorderLayout()
        );

        valueBackground.setBackground(lightBackground);
        valueBackground.setBorder(
                new EmptyBorder(4, 10, 4, 10)
        );

        valueBackground.add(
                value,
                BorderLayout.WEST
        );

        card.add(title, BorderLayout.NORTH);
        card.add(valueBackground, BorderLayout.CENTER);

        switch (heading) {

            case "TOTAL COMPLAINTS":
                totalValue = value;
                break;

            case "PENDING":
                pendingValue = value;
                break;

            case "IN PROGRESS":
                progressValue = value;
                break;

            case "RESOLVED":
                resolvedValue = value;
                break;
        }

        return card;
    }

    // ================= TABLE PANEL =================

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(
                new BorderLayout(0, 12)
        );

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(18, 18, 18, 18)
                )
        );

        // Table heading

        JPanel tableHeader = new JPanel(
                new BorderLayout()
        );

        tableHeader.setBackground(Color.WHITE);

        JLabel title = new JLabel(
                "Complaint History"
        );

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 18)
        );

        title.setForeground(NAVY);

        resultLabel = new JLabel("Showing 0 complaints");

        resultLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        resultLabel.setForeground(MUTED);

        tableHeader.add(title, BorderLayout.WEST);
        tableHeader.add(resultLabel, BorderLayout.EAST);

        panel.add(tableHeader, BorderLayout.NORTH);

        // Table model

        String[] columns = {
                "Complaint ID",
                "Title",
                "Category",
                "Location",
                "Status",
                "Submitted On"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row, int column) {

                return false;
            }
        };

        table = new JTable(model);

        table.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        table.setRowHeight(42);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        table.setShowGrid(false);

        table.setIntercellSpacing(
                new Dimension(0, 0)
        );

        table.setFillsViewportHeight(true);

        table.setBackground(Color.WHITE);

        table.setSelectionBackground(
                new Color(219, 234, 254)
        );

        table.setSelectionForeground(TEXT);

        table.setAutoCreateRowSorter(false);

        // Table header

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(239, 244, 250)
        );

        table.getTableHeader().setForeground(NAVY);

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 45)
        );

        table.getTableHeader().setReorderingAllowed(false);

        // Sorting

        sorter = new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        // Status renderer

        table.getColumnModel()
                .getColumn(4)
                .setCellRenderer(new StatusRenderer());

        // Column widths

        table.getColumnModel().getColumn(0)
                .setPreferredWidth(90);

        table.getColumnModel().getColumn(1)
                .setPreferredWidth(240);

        table.getColumnModel().getColumn(2)
                .setPreferredWidth(130);

        table.getColumnModel().getColumn(3)
                .setPreferredWidth(170);

        table.getColumnModel().getColumn(4)
                .setPreferredWidth(130);

        table.getColumnModel().getColumn(5)
                .setPreferredWidth(180);

        // Double-click to track

        table.addMouseListener(
                new java.awt.event.MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            java.awt.event.MouseEvent e) {

                        if (e.getClickCount() == 2
                                && table.getSelectedRow() != -1) {

                            trackComplaint();
                        }
                    }
                }
        );

        JScrollPane scroll = new JScrollPane(table);

        scroll.setBorder(
                BorderFactory.createLineBorder(BORDER)
        );

        scroll.getViewport().setBackground(Color.WHITE);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ================= BUTTON PANEL =================

    private JPanel createButtonPanel() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        panel.setBackground(BACKGROUND);

        JButton detailsButton =
                createButton("View Details", PURPLE);

        JButton trackButton =
                createButton("Track Complaint", GREEN);

        JButton closeButton =
                createButton("Close", NAVY);

        detailsButton.addActionListener(
                e -> showDetails()
        );

        trackButton.addActionListener(
                e -> trackComplaint()
        );

        closeButton.addActionListener(
                e -> dispose()
        );

        panel.add(detailsButton);
        panel.add(trackButton);
        panel.add(closeButton);

        return panel;
    }

    // ================= LOAD COMPLAINTS =================

    private void loadComplaints() {

        model.setRowCount(0);

        try {

            List<Complaint> complaints =
                    dao.getComplaintsByUserId(
                            user.getUserId()
                    );

            int pending = 0;
            int inProgress = 0;
            int resolved = 0;

            for (Complaint c : complaints) {

                String status = c.getStatus();

                if ("PENDING".equals(status)) {
                    pending++;
                }

                else if ("IN_PROGRESS".equals(status)) {
                    inProgress++;
                }

                else if ("RESOLVED".equals(status)) {
                    resolved++;
                }

                model.addRow(new Object[]{

                        c.getComplaintId(),
                        c.getTitle(),
                        c.getCategory(),
                        c.getLocation(),
                        status,
                        c.getCreatedAt()

                });
            }

            totalValue.setText(
                    String.valueOf(complaints.size())
            );

            pendingValue.setText(
                    String.valueOf(pending)
            );

            progressValue.setText(
                    String.valueOf(inProgress)
            );

            resolvedValue.setText(
                    String.valueOf(resolved)
            );

            if (searchField.getText().trim().isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(
                        RowFilter.regexFilter(
                                "(?i)" + Pattern.quote(
                                        searchField.getText().trim()
                                )
                        )
                );
            }

            updateResultCount();

            if (complaints.isEmpty()) {

                resultLabel.setText(
                        "No complaints submitted yet"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to load complaints:\n"
                    + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= RESULT COUNT =================

    private void updateResultCount() {

        if (resultLabel == null || table == null) {
            return;
        }

        resultLabel.setText(
                "Showing " + table.getRowCount()
                + " of " + model.getRowCount()
                + " complaints"
        );
    }

    // ================= SELECTED COMPLAINT =================

    private int getSelectedComplaintId() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a complaint first.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE
            );

            return -1;
        }

        int modelRow =
                table.convertRowIndexToModel(selectedRow);

        return Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );
    }

    // ================= FIND COMPLAINT =================

    private Complaint findComplaint(int id) {

        try {

            List<Complaint> complaints =
                    dao.getComplaintsByUserId(
                            user.getUserId()
                    );

            for (Complaint c : complaints) {

                if (c.getComplaintId() == id) {
                    return c;
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to retrieve complaint:\n"
                    + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return null;
    }

    // ================= VIEW DETAILS =================

    private void showDetails() {

        int id = getSelectedComplaintId();

        if (id == -1) return;

        Complaint c = findComplaint(id);

        if (c == null) return;

        String details =
                "Complaint ID: " + c.getComplaintId()
                + "\nTitle: " + c.getTitle()
                + "\nCategory: " + c.getCategory()
                + "\nLocation: " + c.getLocation()
                + "\nStatus: " + c.getStatus()
                + "\nSubmitted On: " + c.getCreatedAt()
                + "\n\nDescription:\n" + c.getDescription();

        JTextArea area = new JTextArea(details, 16, 40);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );

        area.setForeground(TEXT);

        area.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        JScrollPane scroll = new JScrollPane(area);

        JOptionPane.showMessageDialog(
                this,
                scroll,
                "Complaint Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ================= TRACK COMPLAINT =================

    private void trackComplaint() {

        int id = getSelectedComplaintId();

        if (id == -1) return;

        Complaint c = findComplaint(id);

        if (c == null) return;

        new ComplaintTrackingFrame(
                user, id
        ).setVisible(true);
    }

    // ================= BUTTON DESIGN =================

    private JButton createButton(
            String text, Color background) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(background);

        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(13, 18, 13, 18)
        );

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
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

            JLabel label = new JLabel(
                    value == null ? "" : value.toString()
            );

            label.setHorizontalAlignment(
                    SwingConstants.CENTER
            );

            label.setFont(
                    new Font("Segoe UI", Font.BOLD, 11)
            );

            label.setOpaque(true);

            String status =
                    value == null ? "" : value.toString();

            if ("PENDING".equals(status)) {

                label.setForeground(
                        new Color(180, 83, 9)
                );

                label.setBackground(
                        new Color(255, 247, 237)
                );

            } else if ("IN_PROGRESS".equals(status)) {

                label.setForeground(
                        new Color(109, 40, 217)
                );

                label.setBackground(
                        new Color(237, 233, 254)
                );

            } else if ("RESOLVED".equals(status)) {

                label.setForeground(
                        new Color(21, 128, 61)
                );

                label.setBackground(
                        new Color(220, 252, 231)
                );

            } else {

                label.setForeground(TEXT);
                label.setBackground(Color.WHITE);
            }

            if (isSelected) {

                label.setBorder(
                        BorderFactory.createLineBorder(
                                new Color(147, 197, 253)
                        )
                );

            } else {

                label.setBorder(
                        new EmptyBorder(2, 4, 2, 4)
                );
            }

            return label;
        }
    }
}
