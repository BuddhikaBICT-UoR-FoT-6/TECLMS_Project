package lms_lecture;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author DUVINDU
 */
public class AddCourses {
    
    private DB_Connection connection = new DB_Connection();
    private Connection conn = connection.getConnection();
    
    public boolean addCourse(String courseId, String courseName, int credits, int level, int semester) {
        String sql = "INSERT INTO course (Course_id, Course_name, Credits, Level, Semester) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, courseId);
            pstmt.setString(2, courseName);
            pstmt.setInt(3, credits);
            pstmt.setInt(4, level);
            pstmt.setInt(5, semester);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            String message = "SQL Error: " + e.getMessage();
            System.out.println(message);
            JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    public boolean deleteCourse(String courseId) {
        String sql = "DELETE FROM course WHERE Course_id = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, courseId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            String message = "SQL Error: " + e.getMessage();
            System.out.println(message);
            JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
