package com.campusfix.dao;
    
import com.campusfix.model.AdminComplaintRecord;
import com.campusfix.model.Complaint;
import com.campusfix.util.DBConnection;

// import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// import java.util.ArrayList;
// import java.util.List;

// import com.campusfix.util.DBConnection;

public class AdminComplaintDAO {

    public List<Complaint> getAllComplaints() {

        List<Complaint> complaints = new ArrayList<>();

        String sql = "SELECT complaint_id, user_id, title, category, " +
                "location, description, status, created_at " +
                "FROM complaints ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                complaints.add(new Complaint(
                    rs.getInt("complaint_id"),
                    rs.getInt("user_id"),
                    rs.getString("title"),
                    rs.getString("category"),
                    rs.getString("location"),
                    rs.getString("description"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at").toString()
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return complaints;
    }

    public boolean updateComplaintStatus(
        int complaintId,
        int adminId,
        String newStatus,
        String remarks) throws SQLException {

    if (newStatus == null ||
            (!newStatus.equals("PENDING")
            && !newStatus.equals("IN_PROGRESS")
            && !newStatus.equals("RESOLVED"))) {
        throw new IllegalArgumentException("Invalid complaint status.");
    }

    String checkAdmin =
            "SELECT role FROM users WHERE user_id = ?";

    String findStudent =
            "SELECT user_id FROM complaints WHERE complaint_id = ?";

    String updateSql =
            "UPDATE complaints SET status = ? WHERE complaint_id = ?";

    String historySql =
            "INSERT INTO complaint_updates " +
            "(complaint_id, updated_by, status, remarks) " +
            "VALUES (?, ?, ?, ?)";

    String notificationSql =
            "INSERT INTO notifications " +
            "(user_id, complaint_id, message) VALUES (?, ?, ?)";

    try (Connection con = DBConnection.getConnection()) {

        con.setAutoCommit(false);

        try {
            // 1. Verify Admin role.
            try (PreparedStatement check = con.prepareStatement(checkAdmin)) {

                check.setInt(1, adminId);

                try (ResultSet rs = check.executeQuery()) {

                    if (!rs.next() || !"ADMIN".equals(rs.getString("role"))) {
                        throw new SQLException(
                                "Only an Admin can update complaints.");
                    }
                }
            }

            // 2. Find the student who owns this complaint.
            int studentId;

            try (PreparedStatement ps = con.prepareStatement(findStudent)) {

                ps.setInt(1, complaintId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException("Complaint not found.");
                    }

                    studentId = rs.getInt("user_id");
                }
            }

            // 3. Update complaint status.
            try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                ps.setString(1, newStatus);
                ps.setInt(2, complaintId);

                int updatedRows = ps.executeUpdate();

                if (updatedRows == 0) {
                    throw new SQLException("Complaint status was not updated.");
                }
            }

            // 4. Save Admin remarks in complaint history.
            try (PreparedStatement ps = con.prepareStatement(historySql)) {

                ps.setInt(1, complaintId);
                ps.setInt(2, adminId);
                ps.setString(3, newStatus);
                ps.setString(4, remarks);

                ps.executeUpdate();
            }

            // 5. Prepare notification message.
            String message =
                    "Your complaint #" + complaintId
                    + " status has been updated to " + newStatus + ".";

            if (remarks != null && !remarks.trim().isEmpty()) {
                message += " Admin remarks: " + remarks.trim();
            }

            // notifications.message has a maximum length of 500.
            if (message.length() > 500) {
                message = message.substring(0, 500);
            }

            // 6. Insert notification for the correct student.
            try (PreparedStatement ps = con.prepareStatement(notificationSql)) {

                ps.setInt(1, studentId);
                ps.setInt(2, complaintId);
                ps.setString(3, message);

                ps.executeUpdate();
            }

            // 7. Commit all three operations together.
            con.commit();

            return true;

        } catch (SQLException | RuntimeException e) {

            // Roll back all operations if anything fails.
            con.rollback();

            throw e;

        } finally {
            con.setAutoCommit(true);
        }
    }
}
    public List<ComplaintUpdate> getComplaintHistory(int complaintId) {

        List<ComplaintUpdate> history = new ArrayList<>();

        String sql = "SELECT cu.update_id, cu.status, cu.remarks, " +
                "cu.created_at, u.full_name " +
                "FROM complaint_updates cu " +
                "JOIN users u ON cu.updated_by = u.user_id " +
                "WHERE cu.complaint_id = ? " +
                "ORDER BY cu.created_at DESC, cu.update_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    history.add(new ComplaintUpdate(
                        rs.getInt("update_id"),
                        rs.getString("status"),
                        rs.getString("remarks"),
                        rs.getTimestamp("created_at").toString(),
                        rs.getString("full_name")
                    ));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return history;
    }

    public static class ComplaintUpdate {

        private final int updateId;
        private final String status;
        private final String remarks;
        private final String createdAt;
        private final String updatedBy;

        public ComplaintUpdate(int updateId, String status,
                String remarks, String createdAt, String updatedBy) {
            this.updateId = updateId;
            this.status = status;
            this.remarks = remarks;
            this.createdAt = createdAt;
            this.updatedBy = updatedBy;
        }

        public int getUpdateId() { return updateId; }
        public String getStatus() { return status; }
        public String getRemarks() { return remarks; }
        public String getCreatedAt() { return createdAt; }
        public String getUpdatedBy() { return updatedBy; }
    }

public List<AdminComplaintRecord> getAllComplaintRecords()
        throws SQLException {

    List<AdminComplaintRecord> records = new ArrayList<>();

    String sql =
        "SELECT c.complaint_id, c.user_id, u.full_name, " +
        "c.title, c.category, c.location, c.status, c.created_at " +
        "FROM complaints c " +
        "INNER JOIN users u ON c.user_id = u.user_id " +
        "ORDER BY c.created_at DESC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            records.add(new AdminComplaintRecord(
                rs.getInt("complaint_id"),
                rs.getInt("user_id"),
                rs.getString("full_name"),
                rs.getString("title"),
                rs.getString("category"),
                rs.getString("location"),
                rs.getString("status"),
                rs.getTimestamp("created_at").toString()
            ));
        }
    }

    return records;
    }


}
