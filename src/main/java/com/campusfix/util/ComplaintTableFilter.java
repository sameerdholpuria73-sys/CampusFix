package com.campusfix.util;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

public class ComplaintTableFilter {

    // Column indexes in the Admin Dashboard table:
    // 0 Complaint ID, 1 Student ID, 2 Title,
    // 3 Category, 4 Location, 5 Status, 6 Submitted On

    public static void attach(
            JTable table,
            JTextField searchField,
            JComboBox<String> statusFilter,
            JComboBox<String> categoryFilter) {

        TableRowSorter<TableModel> sorter =
                new TableRowSorter<>(table.getModel());

        table.setRowSorter(sorter);

        Runnable applyFilters = () -> {
            List<RowFilter<TableModel, Integer>> filters =
                    new ArrayList<>();

            String search = searchField.getText().trim();

            if (!search.isEmpty()) {
                filters.add(RowFilter.regexFilter(
                        "(?i)" + Pattern.quote(search)));
            }

            String status = (String) statusFilter.getSelectedItem();

            if (status != null && !status.equals("All Statuses")) {
                filters.add(RowFilter.regexFilter(
                        "(?i)^" + Pattern.quote(status) + "$", 5));
            }

            String category =
                    (String) categoryFilter.getSelectedItem();

            if (category != null && !category.equals("All Categories")) {
                filters.add(RowFilter.regexFilter(
                        "(?i)^" + Pattern.quote(category) + "$", 3));
            }

            if (filters.isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(RowFilter.andFilter(filters));
            }
        };

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    public void insertUpdate(DocumentEvent e) {
                        applyFilters.run();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        applyFilters.run();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        applyFilters.run();
                    }
                });

        statusFilter.addActionListener(e -> applyFilters.run());
        categoryFilter.addActionListener(e -> applyFilters.run());
    }
}
