import java.sql.*;
import java.util.Scanner;

public class CourseRegistrationApp {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/registrations";
    private static final String USER = "root";
    private static final String PASS = "Ayyappa@123";

    public static void main(String[] args) {
        // Checking for JDBC driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Please ensure mysql-connector-j is in your classpath.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                Scanner scanner = new Scanner(System.in)) {

            boolean running = true;
            while (running) {
                System.out.println("\n--- Student Course Registration System ---");
                System.out.println("1. Add New Student");
                System.out.println("2. View All Courses");
                System.out.println("3. Register Student for a Course");
                System.out.println("4. View Student Registrations");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                int choice;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        StudentManager.addStudent(conn, scanner);
                        break;
                    case 2:
                        CourseManager.viewCourses(conn);
                        break;
                    case 3:
                        RegistrationManager.registerCourse(conn, scanner);
                        break;
                    case 4:
                        RegistrationManager.viewStudentRegistrations(conn, scanner);
                        break;
                    case 5:
                        running = false;
                        System.out.println("Exited...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
    }
}
