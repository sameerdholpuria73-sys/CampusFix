
import com.campusfix.dao.AuthDAO;
import com.campusfix.model.User;

import java.util.Scanner;

public class AuthRoleSecurityTest {

    public static void main(String[] args) {

        AuthDAO authDAO = new AuthDAO();
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println(" CAMPUSFIX ROLE SECURITY TEST");
        System.out.println("==================================");

        // Student credentials
        System.out.print("Enter Student Email: ");
        String studentEmail = scanner.nextLine();

        System.out.print("Enter Student Password: ");
        String studentPassword = scanner.nextLine();

        // TEST 1
        System.out.println("\nTEST 1: Student Login");

        User student = authDAO.loginStudent(
            studentEmail, studentPassword
        );

        if (student != null &&
                "STUDENT".equals(student.getRole())) {
            System.out.println("PASS: Student login successful.");
        } else {
            System.out.println("FAIL: Student login failed.");
        }

        // TEST 2
        System.out.println("\nTEST 2: Student Using Admin Login");

        User wrongAdmin = authDAO.loginAdmin(
            studentEmail, studentPassword
        );

        if (wrongAdmin == null) {
            System.out.println(
                "PASS: Student cannot login as Admin."
            );
        } else {
            System.out.println(
                "FAIL: Student accessed Admin login!"
            );
        }

        // Admin credentials
        System.out.print("\nEnter Admin Email: ");
        String adminEmail = scanner.nextLine();

        System.out.print("Enter Admin Password: ");
        String adminPassword = scanner.nextLine();

        // TEST 3
        System.out.println("\nTEST 3: Admin Login");

        User admin = authDAO.loginAdmin(
            adminEmail, adminPassword
        );

        if (admin != null &&
                "ADMIN".equals(admin.getRole())) {
            System.out.println("PASS: Admin login successful.");
        } else {
            System.out.println("FAIL: Admin login failed.");
        }

        // TEST 4
        System.out.println("\nTEST 4: Admin Using Student Login");

        User wrongStudent = authDAO.loginStudent(
            adminEmail, adminPassword
        );

        if (wrongStudent == null) {
            System.out.println(
                "PASS: Admin cannot login as Student."
            );
        } else {
            System.out.println(
                "FAIL: Admin accessed Student login!"
            );
        }

        System.out.println("\nROLE SECURITY TEST COMPLETED!");

        scanner.close();
    }
}
