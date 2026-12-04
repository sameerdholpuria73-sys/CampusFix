
package com.campusfix.ui;

import com.campusfix.dao.ComplaintReportDAO;
import com.campusfix.dao.ComplaintReportDAO.Summary;
import com.campusfix.dao.ComplaintReportDAO.CategoryReport;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AnalyticsFrame extends JFrame {

    private final ComplaintReportDAO dao;

    private final JLabel totalLabel = new JLabel("0", SwingConstants.CENTER);
    private final JLabel pendingLabel = new JLabel("0", SwingConstants.CENTER);
    private final JLabel progressLabel = new JLabel("0", SwingConstants.CENTER);
    private final JLabel resolvedLabel = new JLabel("0", SwingConstants.CENTER);

    private final DefaultTableModel model;

    public AnalyticsFrame() {

        dao = new ComplaintReportDAO();

        setTitle("CampusFix - Analytics & Reports");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel(
            "Complaint Analytics Dashboard",
            SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        header.add(heading, BorderLayout.CENTER);

        JPanel cards = new JPanel(new GridLayout(1, 4, 12, 12));
        cards.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        cards.add(createCard("Total Complaints", totalLabel));
        cards.add(createCard("Pending", pendingLabel));
        cards.add(createCard("In Progress", progressLabel));
        cards.add(createCard("Resolved", resolvedLabel));

        String[] columns = {"Category", "Number of Complaints"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(30);

        JLabel reportHeading = new JLabel(
            "Category-wise Report",
            SwingConstants.CENTER
        );
        reportHeading.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel reportPanel = new JPanel(new BorderLayout(5, 10));
        reportPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        reportPanel.add(reportHeading, BorderLayout.NORTH);
        reportPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Analytics");
        JButton exportButton = new JButton("Export CSV");
        JButton closeButton = new JButton("Close");
        
        JPanel buttons = new JPanel();

        buttons.add(refreshButton);
        buttons.add(exportButton);
        buttons.add(closeButton);

        add(header, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);
        add(reportPanel, BorderLayout.SOUTH);

        // Keep the controls visible at the bottom.
        JPanel main = new JPanel(new BorderLayout());
        main.add(cards, BorderLayout.NORTH);
        main.add(reportPanel, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);

        add(main, BorderLayout.CENTER);

        refreshButton.addActionListener(e -> loadAnalytics());
        closeButton.addActionListener(e -> dispose());
        exportButton.addActionListener(e ->
    CsvExportFrame.exportComplaints(this)
);

        loadAnalytics();
    }

    private JPanel createCard(String title, JLabel valueLabel) {

        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(15, 5, 15, 5)
        ));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 28));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void loadAnalytics() {

        Summary summary = dao.getSummary();

        totalLabel.setText(String.valueOf(summary.getTotal()));
        pendingLabel.setText(String.valueOf(summary.getPending()));
        progressLabel.setText(String.valueOf(summary.getInProgress()));
        resolvedLabel.setText(String.valueOf(summary.getResolved()));

        model.setRowCount(0);

        List<CategoryReport> reports = dao.getCategoryReports();

        for (CategoryReport report : reports) {
            model.addRow(new Object[] {
                report.getCategory(),
                report.getCount()
            });
        }
    }
}
