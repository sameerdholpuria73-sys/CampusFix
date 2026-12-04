
package com.campusfix.ui;

import com.campusfix.dao.ReportExportDAO;

import javax.swing.*;
import java.io.File;
import java.nio.file.Path;
import java.sql.SQLException;
import java.io.IOException;

public class CsvExportFrame {

    public static void exportComplaints(JFrame parent) {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle("Save CampusFix Complaint Report");
        chooser.setSelectedFile(
            new File("CampusFix_Complaints_Report.csv")
        );

        int result = chooser.showSaveDialog(parent);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = chooser.getSelectedFile();

        String fileName = selectedFile.getName();

        if (!fileName.toLowerCase().endsWith(".csv")) {
            selectedFile = new File(
                selectedFile.getParentFile(),
                fileName + ".csv"
            );
        }

        if (selectedFile.exists()) {

            int overwrite = JOptionPane.showConfirmDialog(
                parent,
                "This file already exists. Do you want to replace it?",
                "Confirm Overwrite",
                JOptionPane.YES_NO_OPTION
            );

            if (overwrite != JOptionPane.YES_OPTION) {
                return;
            }
        }

        try {
            ReportExportDAO dao = new ReportExportDAO();

            Path path = selectedFile.toPath();

            dao.exportComplaintsToCsv(path);

            JOptionPane.showMessageDialog(
                parent,
                "CSV report exported successfully!\n\n" +
                "File: " + selectedFile.getAbsolutePath(),
                "Export Successful",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (SQLException | IOException e) {

            JOptionPane.showMessageDialog(
                parent,
                "Could not export report:\n" + e.getMessage(),
                "Export Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
