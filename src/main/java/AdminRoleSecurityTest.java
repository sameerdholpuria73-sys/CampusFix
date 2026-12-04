
import com.campusfix.dao.AdminComplaintDAO;
import com.campusfix.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminRoleSecurityTest {

    private static String getComplaintStatus(int complaintId)
            throws SQLException {

        String sql =
                "SELECT status FROM complaints WHERE complaint_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, complaintId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getString("status");
                }

                throw new SQLException("Complaint not found.");
            }
        }
    }

    public static void main(String[] args) throws Exception {

        AdminComplaintDAO dao = new AdminComplaintDAO();

        int studentId = 1;       // Rahul Sharma
        int complaintId = 1;     // Rahul's complaint
        String attemptedStatus = "RESOLVED";

        System.out.println("==================================");
        System.out.println(" ADMIN ROLE SECURITY TEST");
        System.out.println("==================================");

        // Capture original status
        String originalStatus = getComplaintStatus(complaintId);

        System.out.println("\nOriginal Status: " + originalStatus);

        // Student attempts to update complaint status
        System.out.println("\nTEST: Student Attempts Admin Operation");

        boolean accessDenied = false;

        try {

            dao.updateComplaintStatus(
                    complaintId,
                    studentId,
                    attemptedStatus,
                    "Unauthorized student update test"
            );

            System.out.println(
                    "FAIL: Student was able to update complaint status!"
            );

        } catch (SQLException e) {

            if (e.getMessage() != null &&
                    e.getMessage().contains("Only an Admin")) {

                accessDenied = true;

                System.out.println(
                        "PASS: Student cannot update complaint status."
                );

            } else {
                throw e;
            }
        }

        // Verify that complaint status was not changed
        String finalStatus = getComplaintStatus(complaintId);

        System.out.println("\nFinal Status: " + finalStatus);

        if (accessDenied && originalStatus.equals(finalStatus)) {

            System.out.println(
                    "PASS: Complaint status remained unchanged."
            );

        } else {

            System.out.println(
                    "FAIL: Complaint status security verification failed."
            );
        }

        System.out.println("\nADMIN ROLE SECURITY TEST COMPLETED!");
    }
}
