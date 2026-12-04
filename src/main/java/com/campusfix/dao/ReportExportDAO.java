
package com.campusfix.dao;

import com.campusfix.util.DBConnection;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportExportDAO {

    public void exportComplaintsToCsv(Path filePath)
            throws SQLException, IOException {

        String sql = """
            SELECT
                c.complaint_id,
                c.user_id,
                u.full_name,
                u.email,
                c.title,
                c.category,
                c.location,
                c.description,
                c.status,
                c.created_at,
                c.updated_at
            FROM complaints c
            JOIN users u ON c.user_id = u.user_id
            ORDER BY c.created_at DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             BufferedWriter writer = Files.newBufferedWriter(
                 filePath, StandardCharsets.UTF_8)) {

            // UTF-8 BOM helps Microsoft Excel recognize UTF-8 correctly.
            writer.write('\uFEFF');

            writer.write(
                "Complaint ID,Student ID,Student Name,Student Email," +
                "Title,Category,Location,Description,Status," +
                "Submitted At,Last Updated At"
            );
            writer.newLine();

            while (rs.next()) {

                String[] values = {
                    String.valueOf(rs.getInt("complaint_id")),
                    String.valueOf(rs.getInt("user_id")),
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("title"),
                    rs.getString("category"),
                    rs.getString("location"),
                    rs.getString("description"),
                    rs.getString("status"),
                    rs.getString("created_at"),
                    rs.getString("updated_at")
                };

                for (int i = 0; i < values.length; i++) {
                    if (i > 0) {
                        writer.write(",");
                    }

                    writer.write(escapeCsv(values[i]));
                }

                writer.newLine();
            }
        }
    }

    private String escapeCsv(String value) {

        if (value == null) {
            return "";
        }

        // Double quotes inside a CSV field must be doubled.
        String escaped = value.replace("\"", "\"\"");

        // Quote fields containing commas, quotes or line breaks.
        if (escaped.contains(",") ||
            escaped.contains("\"") ||
            escaped.contains("\n") ||
            escaped.contains("\r")) {

            return "\"" + escaped + "\"";
        }

        return escaped;
    }
}
