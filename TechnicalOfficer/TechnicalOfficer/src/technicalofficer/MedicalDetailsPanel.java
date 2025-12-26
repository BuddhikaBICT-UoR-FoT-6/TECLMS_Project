package technicalofficer;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.*;
        
public class MedicalDetailsPanel extends JPanel {
    private JTextField studentIdField;
    private JTextField medicalDetailsField;
    private JButton addMedicalDetailsButton;
    
    public MedicalDetailsPanel() {
        studentIdField = new JTextField(10);
        medicalDetailsField = new JTextField(20);
        addMedicalDetailsButton = new JButton("Add Medical Details");
        
        add(new JLabel("Student ID:"));
        add(studentIdField);
        
        add(new JLabel("Medical Details:"));
        add(medicalDetailsField);
        
        add(addMedicalDetailsButton);
        
        addMedicalDetailsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addMedicalDetails();
            }
        });   
    }
    
    private void addMedicalDetails() {
        // Retrieve data from studentIdField and medicalDetailsField
        String studentId = studentIdField.getText().trim();
        String medicalDetails = medicalDetailsField.getText().trim();
        
        // Input validation
        if (studentId.isEmpty() || medicalDetails.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Retrieve data
        String url = "jdbc:mysql://localhost:3306/lms";
        String username = "root";
        String password = "";
        
        String sql = "INSERT INTO medical_details (student_id, medical_details) VALUES (?, ?)";
    
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            // Set parameters for the prepared statement
            statement.setString(1, studentId);
            statement.setString(2, medicalDetails);
            
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Medical details added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add medical details!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Medical Details");

            MedicalDetailsPanel medicalPanel = new MedicalDetailsPanel();

            frame.getContentPane().add(medicalPanel);

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
        });
    }
    
}
