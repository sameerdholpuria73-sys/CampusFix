
package com.campusfix.ui;

import com.campusfix.dao.AdminComplaintDAO;
import com.campusfix.dao.AdminComplaintDAO.ComplaintUpdate;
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
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class AdminDashboardFrame extends JFrame {

    private final User admin;
    private final AdminComplaintDAO dao;

    private final DefaultTableModel tableModel;
    private final JTable table;
    private final TableRowSorter<DefaultTableModel> sorter;

    private final JTextField searchField;

    private final JLabel totalValue;
    private final JLabel pendingValue;
    private final JLabel progressValue;
    private final JLabel resolvedValue;

    private List<Complaint> complaintCache = new ArrayList<>();

    private final Color NAVY = new Color(24, 35,  60);
    private final Color BLUE = new Color(55, 105, 210);
    private final Color BACKGROUND = new Color(244, 247, 252);
    private final Color TEXT = new Color(38, 48, 65);
    private final Color MUTED = new Color(115, 125, 145);
    private final Color WHITE = Color.WHITE;

    public AdminDashboardFrame(User admin) {

        this.admin = admin;
        this.dao = new AdminComplaintDAO();

        setTitle("CampusFix | Admin Dashboard");
        setSize(1250, 780);
        setMinimumSize(new Dimension(1050, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND);

        String[] columns = {
            "Complaint ID", "Student ID", "Title",
            "Category", "Location", "Status", "Submitted On"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        searchField = new JTextField(24);

        totalValue = new JLabel("0");
        pendingValue = new JLabel("0");
        progressValue = new JLabel("0");
        resolvedValue = new JLabel("0");

        buildSidebar();
        buildMainContent();

        loadComplaints();
        setVisible(true);
    }

    // ---------------- COLORS AND STYLES ----------------

    private final Color NAVY_COLOR = new Color(24, 35, 60);

    private JLabel createLabel(String text, int size, Color color, int style) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", style, size));
        label.setForeground(color);
        return label;
    }

    private JButton createButton(String text, Color background) {

        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(background);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(11, 16, 11, 16));

        return button;
    }

    // ---------------- SIDEBAR ----------------

    private void buildSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setPreferredSize(new Dimension(225, 0));
        sidebar.setBackground(NAVY_COLOR);
        sidebar.setBorder(new EmptyBorder(25, 16, 20, 16));

        JLabel logo = createLabel("CampusFix", 25, WHITE, Font.BOLD);
        JLabel role = createLabel("ADMIN PORTAL", 11,
                new Color(175, 190, 215), Font.BOLD);

        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        role.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(role);
        sidebar.add(Box.createVerticalStrut(38));

        sidebar.add(createSidebarButton("Dashboard", true));
        sidebar.add(Box.createVerticalStrut(9));

        JButton complaints = createSidebarButton("All Complaints", false);
        complaints.addActionListener(e -> {
            new AdminComplaintBrowserFrame().setVisible(true);
        });
        sidebar.add(complaints);

        sidebar.add(Box.createVerticalStrut(9));

        JButton analytics = createSidebarButton("Analytics & Reports", false);
        analytics.addActionListener(e -> {
            new AnalyticsFrame().setVisible(true);
        });
        sidebar.add(analytics);

        sidebar.add(Box.createVerticalGlue());

        JLabel adminName = createLabel(
                "Logged in as", 11,
                new Color(175, 190, 215), Font.PLAIN
        );
        JLabel name = createLabel(
                admin.getFullName(), 14, WHITE, Font.BOLD
        );

        adminName.setAlignmentX(Component.LEFT_ALIGNMENT);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(adminName);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(name);
        sidebar.add(Box.createVerticalStrut(18));

        JButton logout = createSidebarButton("Logout", false);
        logout.addActionListener(e -> logout());

        sidebar.add(logout);

        getContentPane().add(sidebar, BorderLayout.WEST);
    }

    private JButton createSidebarButton(String text, boolean active) {

        JButton button = new JButton(text);

        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(WHITE);
        button.setBackground(active ? BLUE : NAVY_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(13, 15, 13, 10));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        return button;
    }

    // ---------------- MAIN CONTENT ----------------

    private void buildMainContent() {

        JPanel main = new JPanel(new BorderLayout(0, 22));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(28, 30, 25, 30));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JPanel welcome = new JPanel();
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));
        welcome.setOpaque(false);

        welcome.add(createLabel(
                "Welcome back, " + admin.getFullName(),
                25, TEXT, Font.BOLD
        ));

        welcome.add(Box.createVerticalStrut(7));

        welcome.add(createLabel(
                "Manage and monitor college complaints from one place.",
                13, MUTED, Font.PLAIN
        ));

        JButton refresh = createButton("Refresh Data", BLUE);
        refresh.addActionListener(e -> loadComplaints());

        top.add(welcome, BorderLayout.WEST);
        top.add(refresh, BorderLayout.EAST);

        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 0));
        cards.setOpaque(false);

        cards.add(createStatCard(
                "TOTAL COMPLAINTS", totalValue,
                new Color(55, 105, 210)
        ));

        cards.add(createStatCard(
                "PENDING", pendingValue,
                new Color(225, 150, 35)
        ));

        cards.add(createStatCard(
                "IN PROGRESS", progressValue,
                new Color(115, 90, 210)
        ));

        cards.add(createStatCard(
                "RESOLVED", resolvedValue,
                new Color(35, 160, 110)
        ));

        JPanel tablePanel = new JPanel(new BorderLayout(0, 15));
        tablePanel.setBackground(WHITE);
        tablePanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setOpaque(false);

        JLabel tableTitle = createLabel(
                "Complaint Management", 19, TEXT, Font.BOLD
        );

        JLabel tableSubtitle = createLabel(
                "View and manage recently submitted complaints",
                12, MUTED, Font.PLAIN
        );

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);
        titlePanel.add(tableTitle);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(tableSubtitle);

        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setPreferredSize(new Dimension(230, 38));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                new EmptyBorder(5, 10, 5, 10)
        ));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        searchPanel.setOpaque(false);
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        tableHeader.add(titlePanel, BorderLayout.WEST);
        tableHeader.add(searchPanel, BorderLayout.EAST);

        configureTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(230, 234, 242)
        ));
        scrollPane.getViewport().setBackground(WHITE);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 9, 0)
        );
        actions.setOpaque(false);

        JButton details = createButton("View Details", BLUE);
        JButton update = createButton(
                "Update Status", new Color(115, 90, 210)
        );
        JButton history = createButton(
                "View History", new Color(80, 100, 125)
        );
        JButton browse = createButton(
                "Advanced Search", new Color(35, 145, 125)
        );

        details.addActionListener(e -> showDetails());
        update.addActionListener(e -> updateStatus());
        history.addActionListener(e -> showHistory());

        browse.addActionListener(e ->
                new AdminComplaintBrowserFrame().setVisible(true)
        );

        actions.add(details);
        actions.add(update);
        actions.add(history);
        actions.add(browse);

        JPanel lower = new JPanel(new BorderLayout(0, 15));
        lower.setOpaque(false);
        lower.add(scrollPane, BorderLayout.CENTER);
        lower.add(actions, BorderLayout.SOUTH);

        tablePanel.add(tableHeader, BorderLayout.NORTH);
        tablePanel.add(lower, BorderLayout.CENTER);


JPanel topSection = new JPanel(new BorderLayout(0, 22));
topSection.setOpaque(false);

// Welcome header
topSection.add(top, BorderLayout.NORTH);

// Statistics cards
cards.setPreferredSize(new Dimension(900, 105));
cards.setMinimumSize(new Dimension(700, 105));
topSection.add(cards, BorderLayout.CENTER);

// Place header and cards at the top
main.add(topSection, BorderLayout.NORTH);

// Complaint table takes remaining space
main.add(tablePanel, BorderLayout.CENTER);


        getContentPane().add(main, BorderLayout.CENTER);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                filterTable();
            }

            public void removeUpdate(DocumentEvent e) {
                filterTable();
            }

            public void changedUpdate(DocumentEvent e) {
                filterTable();
            }
        });
    }

    // ---------------- STATISTICS CARDS ----------------

    private JPanel createStatCard(
            String title, JLabel value, Color accent
    ) {

        JPanel card = new JPanel(new BorderLayout(0, 12));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                new EmptyBorder(18, 17, 18, 17)
        ));

        JLabel heading = createLabel(
                title, 11, MUTED, Font.BOLD
        );

        value.setFont(new Font("Segoe UI", Font.BOLD, 30));
        value.setForeground(TEXT);

        card.add(heading, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // ---------------- TABLE DESIGN ----------------

    private void configureTable() {

        table.setRowHeight(42);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(WHITE);
        table.setSelectionBackground(new Color(225, 237, 255));
        table.setSelectionForeground(TEXT);
        table.setGridColor(new Color(238, 241, 246));
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(
                new Color(240, 244, 250)
        );

        table.getTableHeader().setForeground(TEXT);
        table.getTableHeader().setPreferredSize(new Dimension(0, 42));
        table.getTableHeader().setReorderingAllowed(false);

        table.getColumnModel().getColumn(0).setPreferredWidth(85);
        table.getColumnModel().getColumn(1).setPreferredWidth(85);
        table.getColumnModel().getColumn(2).setPreferredWidth(190);
        table.getColumnModel().getColumn(3).setPreferredWidth(105);
        table.getColumnModel().getColumn(4).setPreferredWidth(150);
        table.getColumnModel().getColumn(5).setPreferredWidth(115);
        table.getColumnModel().getColumn(6).setPreferredWidth(150);

        table.getColumnModel().getColumn(5).setCellRenderer(
                new StatusRenderer()
        );
    }

    private class StatusRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean selected,
                boolean focused, int row, int column
        ) {

            JLabel label = (JLabel) super.getTableCellRendererComponent(
                    table, value, selected, focused, row, column
            );

            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(new Font("Segoe UI", Font.BOLD, 11));
            label.setOpaque(true);

            String status = value == null ? "" : value.toString();

            if (selected) {
                label.setBackground(new Color(225, 237, 255));
                label.setForeground(TEXT);
            } else if ("PENDING".equals(status)) {
                label.setBackground(new Color(255, 244, 220));
                label.setForeground(new Color(170, 105, 10));
            } else if ("IN_PROGRESS".equals(status)) {
                label.setBackground(new Color(239, 233, 255));
                label.setForeground(new Color(105, 75, 180));
            } else if ("RESOLVED".equals(status)) {
                label.setBackground(new Color(225, 247, 236));
                label.setForeground(new Color(25, 130, 85));
            } else {
                label.setBackground(WHITE);
                label.setForeground(TEXT);
            }

            return label;
        }
    }

    // ---------------- SEARCH ----------------

    private void filterTable() {

        String query = searchField.getText().trim();

        if (query.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(query)
                    )
            );
        }
    }

    // ---------------- LOAD COMPLAINTS ----------------

    private void loadComplaints() {

        try {
            complaintCache = dao.getAllComplaints();

            tableModel.setRowCount(0);

            int pending = 0;
            int progress = 0;
            int resolved = 0;

            for (Complaint c : complaintCache) {

                tableModel.addRow(new Object[] {
                    c.getComplaintId(),
                    c.getUserId(),
                    c.getTitle(),
                    c.getCategory(),
                    c.getLocation(),
                    c.getStatus(),
                    c.getCreatedAt()
                });

                if ("PENDING".equals(c.getStatus())) {
                    pending++;
                } else if ("IN_PROGRESS".equals(c.getStatus())) {
                    progress++;
                } else if ("RESOLVED".equals(c.getStatus())) {
                    resolved++;
                }
            }

            totalValue.setText(String.valueOf(complaintCache.size()));
            pendingValue.setText(String.valueOf(pending));
            progressValue.setText(String.valueOf(progress));
            resolvedValue.setText(String.valueOf(resolved));

        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not load complaints: " + e.getMessage(),
                    "Loading Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ---------------- SELECTED COMPLAINT ----------------

    private int getSelectedComplaintId() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a complaint first."
            );
            return -1;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        return ((Number) tableModel.getValueAt(modelRow, 0)).intValue();
    }

    private Complaint findComplaint(int complaintId) {

        for (Complaint c : complaintCache) {
            if (c.getComplaintId() == complaintId) {
                return c;
            }
        }

        return null;
    }

    // ---------------- VIEW DETAILS ----------------

    private void showDetails() {

        int complaintId = getSelectedComplaintId();

        if (complaintId == -1) return;

        Complaint c = findComplaint(complaintId);

        if (c == null) {
            JOptionPane.showMessageDialog(this, "Complaint not found.");
            return;
        }

        String details =
                "Complaint ID: " + c.getComplaintId() +
                "\nStudent ID: " + c.getUserId() +
                "\nTitle: " + c.getTitle() +
                "\nCategory: " + c.getCategory() +
                "\nLocation: " + c.getLocation() +
                "\nStatus: " + c.getStatus() +
                "\nSubmitted On: " + c.getCreatedAt() +
                "\n\nDescription:\n" + c.getDescription();

        JTextArea area = new JTextArea(details, 15, 40);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area.setBorder(new EmptyBorder(12, 12, 12, 12));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "Complaint Details",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ---------------- UPDATE STATUS ----------------

    private void updateStatus() {

        int complaintId = getSelectedComplaintId();

        if (complaintId == -1) return;

        Complaint complaint = findComplaint(complaintId);

        if (complaint == null) {
            JOptionPane.showMessageDialog(this, "Complaint not found.");
            return;
        }

        String[] statuses = {
            "PENDING", "IN_PROGRESS", "RESOLVED"
        };

        JComboBox<String> statusBox = new JComboBox<>(statuses);
        statusBox.setSelectedItem(complaint.getStatus());

        JTextArea remarksArea = new JTextArea(5, 28);
        remarksArea.setLineWrap(true);
        remarksArea.setWrapStyleWord(true);

        JPanel panel = new JPanel(new BorderLayout(8, 10));
        panel.add(new JLabel("Select New Status:"), BorderLayout.NORTH);
        panel.add(statusBox, BorderLayout.CENTER);

        JPanel remarksPanel = new JPanel(new BorderLayout(5, 5));
        remarksPanel.add(
                new JLabel("Admin Remarks:"),
                BorderLayout.NORTH
        );
        remarksPanel.add(
                new JScrollPane(remarksArea),
                BorderLayout.CENTER
        );

        panel.add(remarksPanel, BorderLayout.SOUTH);

        int choice = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Update Complaint #" + complaintId,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (choice != JOptionPane.OK_OPTION) return;

        String newStatus = (String) statusBox.getSelectedItem();
        String remarks = remarksArea.getText().trim();

        if (remarks.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Admin remarks."
            );
            return;
        }

        try {

            dao.updateComplaintStatus(
                    complaintId,
                    admin.getUserId(),
                    newStatus,
                    remarks
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Complaint status updated successfully!"
            );

            loadComplaints();

        } catch (SQLException | IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not update complaint: " + e.getMessage(),
                    "Update Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ---------------- COMPLAINT HISTORY ----------------

    private void showHistory() {

        int complaintId = getSelectedComplaintId();

        if (complaintId == -1) return;

        List<ComplaintUpdate> history =
                dao.getComplaintHistory(complaintId);

        if (history.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No update history found for this complaint."
            );
            return;
        }

        StringBuilder details = new StringBuilder();

        details.append("History for Complaint #")
                .append(complaintId)
                .append("\n\n");

        for (ComplaintUpdate update : history) {

            details.append("Update ID: ")
                    .append(update.getUpdateId())
                    .append("\nStatus: ")
                    .append(update.getStatus())
                    .append("\nAdmin: ")
                    .append(update.getUpdatedBy())
                    .append("\nRemarks: ")
                    .append(update.getRemarks())
                    .append("\nDate: ")
                    .append(update.getCreatedAt())
                    .append("\n")
                    .append("--------------------------------\n");
        }

        JTextArea area = new JTextArea(details.toString(), 18, 45);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        area.setBorder(new EmptyBorder(12, 12, 12, 12));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(area),
                "Complaint Update History",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ---------------- LOGOUT ----------------

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            new AdminLoginFrame().setVisible(true);
        }
    }
}
