
package com.campusfix.dao;

import com.campusfix.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintReportDAO {

    public static class Summary {
        private final int total;
        private final int pending;
        private final int inProgress;
        private final int resolved;

        public Summary(int total, int pending,
                       int inProgress, int resolved) {
            this.total = total;
            this.pending = pending;
            this.inProgress = inProgress;
            this.resolved = resolved;
        }

        public int getTotal() { return total; }
        public int getPending() { return pending; }
        public int getInProgress() { return inProgress; }
        public int getResolved() { return resolved; }
    }

    public static class CategoryReport {
        private final String category;
        private final int count;

        public CategoryReport(String category, int count) {
            this.category = category;
            this.count = count;
        }

        public String getCategory() { return category; }
        public int getCount() { return count; }
    }

    public Summary getSummary() {

        String sql = """
            SELECT
                COUNT(*) AS total,
                COALESCE(SUM(status = 'PENDING'), 0) AS pending,
                COALESCE(SUM(status = 'IN_PROGRESS'), 0) AS in_progress,
                COALESCE(SUM(status = 'RESOLVED'), 0) AS resolved
            FROM complaints
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new Summary(
                    rs.getInt("total"),
                    rs.getInt("pending"),
                    rs.getInt("in_progress"),
                    rs.getInt("resolved")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new Summary(0, 0, 0, 0);
    }

    public List<CategoryReport> getCategoryReports() {

        List<CategoryReport> reports = new ArrayList<>();

        String sql = """
            SELECT category, COUNT(*) AS complaint_count
            FROM complaints
            GROUP BY category
            ORDER BY complaint_count DESC, category ASC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reports.add(new CategoryReport(
                    rs.getString("category"),
                    rs.getInt("complaint_count")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reports;
    }
}
