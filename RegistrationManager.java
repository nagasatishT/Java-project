import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class RegistrationManager {
    public static void registerCourse(Connection conn, Scanner scanner) {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Course ID: ");
            int courseId = Integer.parseInt(scanner.nextLine());

            String sql = "INSERT INTO student_courses (student_id, course_id) VALUES (?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId);
                pstmt.setInt(2, courseId);
                pstmt.executeUpdate();
                System.out.println("Successfully registered for the course!");
            } catch (SQLException e) {
                System.out.println("Registration failed. Please check if the IDs are correct or if the student is already registered for this course.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input for ID.");
        }
    }

    public static void viewStudentRegistrations(Connection conn, Scanner scanner) {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine());

            String sql = "SELECT c.course_id, c.course_name, c.credits " +
                         "FROM courses c " +
                         "JOIN student_courses sc ON c.course_id = sc.course_id " +
                         "WHERE sc.student_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, studentId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    System.out.println("\n--- Registered Courses for Student ID " + studentId + " ---");
                    boolean hasCourses = false;
                    while (rs.next()) {
                        hasCourses = true;
                        System.out.printf("Course ID: %d | %s (%d credits)%n", 
                            rs.getInt("course_id"), 
                            rs.getString("course_name"), 
                            rs.getInt("credits"));
                    }
                    if (!hasCourses) {
                        System.out.println("No courses registered for this student.");
                    }
                }
            } catch (SQLException e) {
                System.out.println("Error fetching registrations: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input for ID.");
        }
    }
}
