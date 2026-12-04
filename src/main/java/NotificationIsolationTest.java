import com.campusfix.dao.NotificationDAO;
import com.campusfix.model.Notification;

import java.util.List;

public class NotificationIsolationTest {

    public static void main(String[] args) throws Exception {

        NotificationDAO dao = new NotificationDAO();

        int studentA = 1; // Rahul Sharma
        int studentB = 2; // Priya Verma

        System.out.println("==================================");
        System.out.println(" NOTIFICATION ISOLATION SECURITY");
        System.out.println("==================================");

        // TEST 1: Student A sees only their notifications.
        System.out.println("\nTEST 1: Student A Notification Access");

        List<Notification> studentANotifications =
                dao.getNotificationsByUserId(studentA);

        boolean studentAValid = true;

        for (Notification n : studentANotifications) {
            if (n.getUserId() != studentA) {
                studentAValid = false;
                break;
            }
        }

        System.out.println(
                studentAValid
                ? "PASS: Student A sees only their notifications."
                : "FAIL: Notification isolation problem!"
        );

        // TEST 2: Student B sees only their notifications.
        System.out.println("\nTEST 2: Student B Notification Access");

        List<Notification> studentBNotifications =
                dao.getNotificationsByUserId(studentB);

        boolean studentBValid = true;

        for (Notification n : studentBNotifications) {
            if (n.getUserId() != studentB) {
                studentBValid = false;
                break;
            }
        }

        System.out.println(
                studentBValid
                ? "PASS: Student B sees only their notifications."
                : "FAIL: Notification isolation problem!"
        );

        // TEST 3: Student B cannot mark Student A's notification as read.
        System.out.println("\nTEST 3: Unauthorized Mark As Read");

        if (studentANotifications.isEmpty()) {

            System.out.println(
                    "SKIPPED: Student A has no notifications to test."
            );

        } else {

            int notificationId =
                    studentANotifications.get(0).getNotificationId();

            boolean updated =
                    dao.markAsRead(notificationId, studentB);

            System.out.println(
                    !updated
                    ? "PASS: Student B cannot modify Student A's notification."
                    : "FAIL: Unauthorized notification modification!"
            );
        }

        System.out.println("\nSECURITY TEST COMPLETED!");
    }
}
