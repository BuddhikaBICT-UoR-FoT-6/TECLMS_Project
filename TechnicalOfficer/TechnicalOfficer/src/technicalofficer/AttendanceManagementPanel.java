package technicalofficer;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.*;

public class AttendanceManagementPanel extends JPanel{
    private JTextField studentIdField;
    private JTextField statusField;
    private JTextField dateField;
    private JTextField courseIdField;
    private JButton addAttendanceButton;
    
    public AttendanceManagementPanel(){
        studentIdField = new JTextField(10);
        statusField = new JTextField(10);
        dateField = new JTextField(10);
        courseIdField = new JTextField(10);
        addAttendanceButton = new JButton("Add Attendance");
                
        add(new JLabel("Student ID: "));
        add(studentIdField);
        
        add(new JLabel("Status: "));
        add(statusField);
        
        add(new JLabel("Date (YYYY-MM-DD): "));
        add(dateField);
        
        add(new JLabel("Course ID: "));
        add(courseIdField);
        
        add(addAttendanceButton);
        
        addAttendanceButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                addAttendance();
            }
        });
    }
    
    private int getCourseIdByCode(String courseCode) {
        int courseId = -1;
        String url = "jdbc:mysql://localhost:3306/lms";
        String username = "root";
        String password = "";
        String sql = "SELECT course_id FROM courses WHERE course_code = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, courseCode);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    courseId = resultSet.getInt("course_id");
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return courseId;
    }

    private void addAttendance() {
        String studentId = studentIdField.getText();
        String status = statusField.getText();
        String date = dateField.getText();
        String courseCode = courseIdField.getText();

        if (studentId.isEmpty() || status.isEmpty() || date.isEmpty() || courseCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        String url = "jdbc:mysql://localhost:3306/lms";
        String username = "root";
        String password = "";
        String sql = "INSERT INTO attendance (student_id, status, date, course_code) VALUES (?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, Integer.parseInt(studentId));
            statement.setString(2, status);
            statement.setString(3, date);
            statement.setString(4, courseCode);

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Attendance added successfully!");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add attendance!");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID must be a number!");
        }
    }

    private void clearFields() {
        studentIdField.setText("");
        statusField.setText("");
        dateField.setText("");
        courseIdField.setText("");
    }

    
    public static void main(String[] args) {
    // Create the frame
    JFrame frame = new JFrame("Attendance Management");

    // Create an instance of AttendanceManagementPanel
    AttendanceManagementPanel attendancePanel = new AttendanceManagementPanel();

    // Add the AttendanceManagementPanel instance to the frame
    frame.getContentPane().add(attendancePanel);

    // Set frame properties
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.pack();
    frame.setVisible(true);
    }
    
    
}
