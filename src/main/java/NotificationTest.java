
import com.campusfix.dao.NotificationDAO;
import com.campusfix.model.Notification;

import java.util.List;

public class NotificationTest {

    public static void main(String[] args) {

        NotificationDAO dao = new NotificationDAO();

        // Use an existing student ID from your database
        int studentId = 1;

        // Use an existing complaint ID belonging to that student
        int complaintId = 1;

        try {

            System.out.println("================================");
            System.out.println(" CAMPUSFIX NOTIFICATION TEST");
            System.out.println("================================");

            // 1. Create notification
            dao.createNotification(
                studentId,
                complaintId,
                "Your complaint status has been updated by Admin."
            );

            System.out.println("\n1. Notification created successfully!");

            // 2. Get unread count
            int unread = dao.getUnreadCount(studentId);

            System.out.println("\n2. Unread Notifications: " + unread);

            // 3. Get all notifications
            List<Notification> notifications =
                dao.getNotificationsByUserId(studentId);

            System.out.println("\n3. Notification List:");

            for (Notification notification : notifications) {

                System.out.println("--------------------------------");
                System.out.println(
                    "Notification ID: " +
                    notification.getNotificationId()
                );

                System.out.println(
                    "Complaint ID: " +
                    notification.getComplaintId()
                );

                System.out.println(
                    "Message: " +
                    notification.getMessage()
                );

                System.out.println(
                    "Read: " + notification.isRead()
                );

                System.out.println(
                    "Created At: " +
                    notification.getCreatedAt()
                );
            }

            // 4. Mark latest notification as read
            if (!notifications.isEmpty()) {

                int latestId =
                    notifications.get(0).getNotificationId();

                boolean updated =
                    dao.markAsRead(latestId, studentId);

                System.out.println(
                    "\n4. Mark as Read: " + updated
                );
            }

            // 5. Check unread count again
            int finalUnread = dao.getUnreadCount(studentId);

            System.out.println(
                "\n5. Final Unread Count: " + finalUnread
            );

            System.out.println("\nNOTIFICATION TEST COMPLETED!");

        } catch (Exception e) {

            System.out.println("NOTIFICATION TEST FAILED!");
            e.printStackTrace();
        }
    }
}
