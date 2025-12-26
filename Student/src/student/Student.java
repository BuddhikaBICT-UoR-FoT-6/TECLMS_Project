/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student;


import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Genshin
 */
public class Student {

    /**
     * @param args the command line arguments
     * 
     * 
     */
    Connection conn = null;
    MyDbConnector mdc=new MyDbConnector();
    
    
    public ResultSet getMarkGrade(int studentId, String courseId) throws SQLException {
        ResultSet result = null;
        
        try {
            conn = mdc.getMyConnection();
            String marksGrade = "SELECT * FROM student_mark WHERE student_Reg_no=? AND course_Course_id=?";
            
            PreparedStatement ps = conn.prepareStatement(marksGrade);
            ps.setInt(1, studentId);
            ps.setString(2, courseId);
            
            result = ps.executeQuery();
            
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return result;
    }
    
  
    
    public double calculateGrade(int studentId) throws ClassNotFoundException, SQLException {
        double totalPoint = 0.0;
        ResultSet result = null;
       
        try {
            conn = mdc.getMyConnection();
            String selectSql = "SELECT * FROM student_mark, course WHERE student_mark.student_Reg_no=? AND course.Course_id=student_mark.course_Course_id";
            PreparedStatement ps = conn.prepareStatement(selectSql);
            ps.setInt(1, studentId);
            result = ps.executeQuery(); 
            
            while (result.next()) {
                String grade = result.getString("Grade");
                double courseCredit = result.getDouble("Credits");
                
                if (grade != null) {
                    switch (grade) {
                        case "A+" -> totalPoint += courseCredit * 4.3;
                        case "A" -> totalPoint += courseCredit * 4.0;
                        case "A-" -> totalPoint += courseCredit * 3.7;
                        case "B+" -> totalPoint += courseCredit * 3.3;
                        case "B" -> totalPoint += courseCredit * 3.0;
                        case "B-" -> totalPoint += courseCredit * 2.7;
                        case "C+" -> totalPoint += courseCredit * 2.3;
                        case "C" -> totalPoint += courseCredit * 2.0;
                        case "C-" -> totalPoint += courseCredit * 1.7;
                        case "D+" -> totalPoint += courseCredit * 1.3;
                        case "D" -> totalPoint += courseCredit * 1.0;
                        case "F" -> totalPoint += courseCredit * 0.0;
                        default -> totalPoint += courseCredit * 0.0;
                    }
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(Student.class.getName()).log(Level.SEVERE, null, ex);
        }

        return totalPoint;  
    }
    
    
    
    
    
    
    public int calculateCourseCredit(int studentId) throws SQLException, ClassNotFoundException {
        int totalCredit = 0;
        ResultSet result = null;
    
        conn = mdc.getMyConnection();
        String selectSql = "SELECT * FROM student_course, course WHERE student_course.Student_id=? AND course.Course_id=student_course.Course_id";   
        PreparedStatement ps = conn.prepareStatement(selectSql);
        ps.setInt(1, studentId);
        result = ps.executeQuery(); 
        
        while (result.next()) {
            int credit = result.getInt("Credits");
            totalCredit += credit;
        }
        
        return totalCredit;
    }
    
    
    
    
    
    
    
    
    public double calculateStudentGPA(double grade, int totalCredit) {
        if (totalCredit == 0) {
            return 0.0;
        }
        return grade / totalCredit;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
        
    
    
    
    
    
    
    
    
  
    
}
