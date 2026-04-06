import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CourseManager {
    public static void viewCourses(Connection conn) {
        String sql = "SELECT * FROM courses";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- Available Courses ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %s | Credits: %d%n", 
                    rs.getInt("course_id"), 
                    rs.getString("course_name"), 
                    rs.getInt("credits"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching courses: " + e.getMessage());
        }
    }
}
