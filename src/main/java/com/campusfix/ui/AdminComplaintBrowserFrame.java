package com.campusfix.ui;

import com.campusfix.dao.AdminComplaintDAO;
import com.campusfix.model.AdminComplaintRecord;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class AdminComplaintBrowserFrame extends JFrame {

    private JTextField searchField;
    private JComboBox<String> statusFilter;
    private JComboBox<String> categoryFilter;

    private JTable table;
    private DefaultTableModel model;
    private TableRowSorter<DefaultTableModel> sorter;

    private JLabel resultCount;

    private final AdminComplaintDAO dao = new AdminComplaintDAO();

    private final Color NAVY = new Color(24, 35, 60);
    private final Color BLUE = new Color(55, 105, 210);
    private final Color BACKGROUND = new Color(244, 247, 252);
    private final Color TEXT = new Color(38, 48, 65);
    private final Color MUTED = new Color(115, 125, 145);
    private final Color WHITE = Color.WHITE;

    public AdminComplaintBrowserFrame() {

        setTitle("CampusFix | Complaint Management");
        setSize(1250, 750);
        setMinimumSize(new Dimension(1050, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(BACKGROUND);

        createUI();
        loadComplaints();
    }

    // ---------------- MAIN UI ----------------

    private void createUI() {

        setLayout(new BorderLayout());

        JPanel main = new JPanel(new BorderLayout(0, 22));
        main.setBackground(BACKGROUND);
        main.setBorder(new EmptyBorder(25, 28, 25, 28));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setOpaque(false);

        JLabel heading = createLabel(
                "Complaint Management",
                26, TEXT, Font.BOLD
        );

        JLabel subtitle = createLabel(
                "Search, filter and manage all student complaints.",
                13, MUTED, Font.PLAIN
        );

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(6));
        headingPanel.add(subtitle);

        JButton refreshButton = createButton("Refresh Data", BLUE);
        refreshButton.addActionListener(e -> loadComplaints());

        header.add(headingPanel, BorderLayout.WEST);
        header.add(refreshButton, BorderLayout.EAST);

        // Filter panel
        JPanel filterPanel = createFilterPanel();

        // Table panel
        JPanel tablePanel = createTablePanel();

        JPanel topSection = new JPanel(new BorderLayout(0, 20));
        topSection.setOpaque(false);
        topSection.add(header, BorderLayout.NORTH);
        topSection.add(filterPanel, BorderLayout.CENTER);

        main.add(topSection, BorderLayout.NORTH);
        main.add(tablePanel, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);
    }

    // ---------------- LABEL AND BUTTON STYLES ----------------

    private JLabel createLabel(
            String text, int size, Color color, int style
    ) {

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

    // ---------------- FILTER PANEL ----------------

    private JPanel createFilterPanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = createLabel(
                "Search & Advanced Filters",
                17, TEXT, Font.BOLD
        );

        JLabel description = createLabel(
                "Find complaints using ID, student name, title or status.",
                12, MUTED, Font.PLAIN
        );

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setOpaque(false);

        headingPanel.add(title);
        headingPanel.add(Box.createVerticalStrut(5));
        headingPanel.add(description);

        searchField = new JTextField(20);
        styleInput(searchField);

        statusFilter = new JComboBox<>(new String[] {
            "All Status",
            "PENDING",
            "IN_PROGRESS",
            "RESOLVED"
        });

        categoryFilter = new JComboBox<>(new String[] {
            "All Categories",
            "Electrical",
            "Water Supply",
            "Cleanliness",
            "Internet / WiFi",
            "Classroom",
            "Furniture",
            "Other"
        });

        styleCombo(statusFilter);
        styleCombo(categoryFilter);

        JPanel controls = new JPanel(new GridBagLayout());
        controls.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        controls.add(createLabel("Search Complaints", 12, TEXT, Font.BOLD), gbc);

        gbc.gridx = 1;
        controls.add(createLabel("Status", 12, TEXT, Font.BOLD), gbc);

        gbc.gridx = 2;
        controls.add(createLabel("Category", 12, TEXT, Font.BOLD), gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 2;
        controls.add(searchField, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        controls.add(statusFilter, gbc);

        gbc.gridx = 2;
        gbc.weightx = 1;
        controls.add(categoryFilter, gbc);

        JButton searchButton = createButton("Apply Filters", BLUE);
        JButton resetButton = createButton(
                "Clear Filters", new Color(95, 110, 135)
        );

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(searchButton);
        buttons.add(resetButton);

        gbc.gridx = 3;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.insets = new Insets(5, 5, 5, 0);
        controls.add(buttons, gbc);

        panel.add(headingPanel, BorderLayout.NORTH);
        panel.add(controls, BorderLayout.CENTER);

        searchButton.addActionListener(e -> applyFilters());

        searchField.addActionListener(e -> applyFilters());

        statusFilter.addActionListener(e -> applyFilters());

        categoryFilter.addActionListener(e -> applyFilters());

        resetButton.addActionListener(e -> {
            searchField.setText("");
            statusFilter.setSelectedIndex(0);
            categoryFilter.setSelectedIndex(0);
            applyFilters();
        });

        // Live search while typing
        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

            public void insertUpdate(DocumentEvent e) {
                applyFilters();
            }

            public void removeUpdate(DocumentEvent e) {
                applyFilters();
            }

            public void changedUpdate(DocumentEvent e) {
                applyFilters();
            }
        });

        return panel;
    }

    private void styleInput(JTextField field) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(230, 40));

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(220, 225, 235)
                ),
                new EmptyBorder(7, 10, 7, 10)
        ));
    }

    private void styleCombo(JComboBox<String> combo) {

        combo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        combo.setBackground(WHITE);
        combo.setPreferredSize(new Dimension(160, 40));
    }

    // ---------------- TABLE PANEL ----------------

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel title = createLabel(
                "All Student Complaints",
                18, TEXT, Font.BOLD
        );

        resultCount = createLabel(
                "Showing 0 complaints",
                12, MUTED, Font.BOLD
        );

        top.add(title, BorderLayout.WEST);
        top.add(resultCount, BorderLayout.EAST);

        String[] columns = {
            "Complaint ID",
            "Student ID",
            "Student Name",
            "Title",
            "Category",
            "Location",
            "Status",
            "Submitted At"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        configureTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(
                new Color(230, 234, 242)
        ));

        scrollPane.getViewport().setBackground(WHITE);

        JButton detailsButton = createButton(
                "View Details", BLUE
        );

        JButton exportButton = createButton(
                "Export Filtered CSV", new Color(35, 145, 125)
        );

        JButton refreshButton = createButton(
                "Refresh", new Color(80, 100, 125)
        );

        detailsButton.addActionListener(e -> openComplaintDetails());
        exportButton.addActionListener(e -> exportFilteredCSV());
        refreshButton.addActionListener(e -> loadComplaints());

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );

        actions.setOpaque(false);
        actions.add(detailsButton);
        actions.add(exportButton);
        actions.add(refreshButton);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(actions, BorderLayout.SOUTH);

        return panel;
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
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 43)
        );

        table.getTableHeader().setReorderingAllowed(false);

        table.getColumnModel().getColumn(0).setPreferredWidth(85);
        table.getColumnModel().getColumn(1).setPreferredWidth(85);
        table.getColumnModel().getColumn(2).setPreferredWidth(135);
        table.getColumnModel().getColumn(3).setPreferredWidth(190);
        table.getColumnModel().getColumn(4).setPreferredWidth(115);
        table.getColumnModel().getColumn(5).setPreferredWidth(145);
        table.getColumnModel().getColumn(6).setPreferredWidth(115);
        table.getColumnModel().getColumn(7).setPreferredWidth(155);

        table.getColumnModel().getColumn(6).setCellRenderer(
                new StatusRenderer()
        );
    }

    // ---------------- STATUS COLORS ----------------

    private class StatusRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean selected,
                boolean focused,
                int row,
                int column
        ) {

            JLabel label = (JLabel)
                    super.getTableCellRendererComponent(
                            table, value, selected,
                            focused, row, column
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

    // ---------------- LOAD COMPLAINTS ----------------

    private void loadComplaints() {

        try {

            model.setRowCount(0);

            List<AdminComplaintRecord> records =
                    dao.getAllComplaintRecords();

            for (AdminComplaintRecord record : records) {

                model.addRow(new Object[] {
                    record.getComplaintId(),
                    record.getStudentId(),
                    record.getStudentName(),
                    record.getTitle(),
                    record.getCategory(),
                    record.getLocation(),
                    record.getStatus(),
                    record.getCreatedAt()
                });
            }

            applyFilters();

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load complaints:\n" + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ---------------- APPLY FILTERS ----------------

    private void applyFilters() {

        List<RowFilter<DefaultTableModel, Integer>> filters =
                new ArrayList<>();

        String search = searchField.getText().trim();

        if (!search.isEmpty()) {

            String regex = "(?i)" + Pattern.quote(search);

            filters.add(
                RowFilter.regexFilter(regex, 0, 1, 2, 3, 6)
        );
        }

        String selectedStatus =
                (String) statusFilter.getSelectedItem();

        if (selectedStatus != null &&
                !selectedStatus.equals("All Status")) {

            filters.add(
                    RowFilter.regexFilter(
                            "^" + Pattern.quote(selectedStatus) + "$",
                            6
                    )
            );
        }

        String selectedCategory =
                (String) categoryFilter.getSelectedItem();

        if (selectedCategory != null &&
                !selectedCategory.equals("All Categories")) {

            filters.add(
                    RowFilter.regexFilter(
                            "^" + Pattern.quote(selectedCategory) + "$",
                            4
                    )
            );
        }

        if (filters.isEmpty()) {

            sorter.setRowFilter(null);

        } else {

            sorter.setRowFilter(RowFilter.andFilter(filters));
        }

        updateResultCount();
    }

    private void updateResultCount() {

        int visible = table.getRowCount();
        int total = model.getRowCount();

        resultCount.setText(
                "Showing " + visible + " of " + total + " complaints"
        );
    }

    // ---------------- VIEW DETAILS ----------------

    private void openComplaintDetails() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a complaint first!"
            );

            return;
        }

        int modelRow = table.convertRowIndexToModel(selectedRow);

        int complaintId = Integer.parseInt(
                model.getValueAt(modelRow, 0).toString()
        );

        new ComplaintDetailsFrame(complaintId).setVisible(true);
    }

    // ---------------- EXPORT FILTERED CSV ----------------

    private void exportFilteredCSV() {

        if (table.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "No complaints available to export.",
                    "Export CSV",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Save Filtered Complaints CSV");

        chooser.setSelectedFile(
                new File("CampusFix_Filtered_Complaints.csv")
        );

        int result = chooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        if (!file.getName().toLowerCase().endsWith(".csv")) {

            file = new File(file.getAbsolutePath() + ".csv");
        }

        if (file.exists()) {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "File already exists. Replace it?",
                    "Confirm Export",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                file.toPath(),
                StandardCharsets.UTF_8
        )) {

            // UTF-8 BOM for Excel compatibility
            writer.write('\uFEFF');

            // CSV header
            for (int col = 0; col < model.getColumnCount(); col++) {

                if (col > 0) {
                    writer.write(",");
                }

                writer.write(
                        escapeCSV(model.getColumnName(col))
                );
            }

            writer.newLine();

            // Export only visible filtered rows
            for (int viewRow = 0;
                    viewRow < table.getRowCount();
                    viewRow++) {

                int modelRow =
                        table.convertRowIndexToModel(viewRow);

                for (int col = 0;
                        col < model.getColumnCount();
                        col++) {

                    if (col > 0) {
                        writer.write(",");
                    }

                    Object value = model.getValueAt(modelRow, col);

                    writer.write(
                            escapeCSV(
                                    value == null
                                            ? ""
                                            : value.toString()
                            )
                    );
                }

                writer.newLine();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Filtered complaints exported successfully!\n\n"
                            + "Records exported: " + table.getRowCount()
                            + "\n\nFile: " + file.getAbsolutePath(),
                    "Export Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "CSV Export Error:\n" + ex.getMessage(),
                    "Export Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ---------------- CSV ESCAPING ----------------

    private String escapeCSV(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // ---------------- MAIN METHOD ----------------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AdminComplaintBrowserFrame frame =
                    new AdminComplaintBrowserFrame();

            frame.setVisible(true);
        });
    }
}
