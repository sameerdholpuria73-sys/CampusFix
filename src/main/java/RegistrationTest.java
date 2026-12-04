
import com.campusfix.dao.UserDAO;

public class RegistrationTest {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        try {

            boolean result = userDAO.registerStudent(
                "Aman Kumar",
                "aman.test@gmail.com",
                "CampusFix@2026"
            );

            if (result) {
                System.out.println(
                    "Student registered successfully!"
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Registration failed: " + e.getMessage()
            );
        }
    }
}
