
import com.campusfix.dao.StudentComplaintDAO;
import com.campusfix.dao.StudentComplaintDAO.TrackingRecord;
import java.util.List;

public class OwnershipSecurityTest {

    public static void main(String[] args) {

        StudentComplaintDAO dao = new StudentComplaintDAO();

        int studentA = 1;
        int studentBComplaint = 2;
        int studentAComplaint = 1;

        System.out.println("==================================");
        System.out.println(" CAMPUSFIX OWNERSHIP SECURITY TEST");
        System.out.println("==================================");

        // Test 1: Student A tries to access Student B's complaint.
        System.out.println("\nTEST 1: Unauthorized Complaint Access");

        List<TrackingRecord> unauthorized =
                dao.getComplaintTimeline(studentBComplaint, studentA);

        if (unauthorized.isEmpty()) {
            System.out.println("PASS: Student A cannot access Student B's complaint.");
        } else {
            System.out.println("FAIL: Unauthorized complaint access detected!");
        }

        // Test 2: Student A accesses their own complaint.
        System.out.println("\nTEST 2: Authorized Complaint Access");

        List<TrackingRecord> authorized =
                dao.getComplaintTimeline(studentAComplaint, studentA);

        if (!authorized.isEmpty()) {
            System.out.println("PASS: Student A can access their own complaint.");
        } else {
            System.out.println("FAIL: Student A cannot access their own complaint.");
        }

        System.out.println("\nSECURITY TEST COMPLETED!");
    }
}
