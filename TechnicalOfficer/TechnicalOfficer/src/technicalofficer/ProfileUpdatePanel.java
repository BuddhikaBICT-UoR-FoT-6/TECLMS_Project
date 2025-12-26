package technicalofficer;

import javax.swing.*;
import java.sql.*;

public class ProfileUpdatePanel extends JPanel {
    private JTextField staffNoField;
    private JTextField addressField;
    private JTextField positionField;
    private JTextField countryField;
    private JTextField telephoneField;
    private JTextField departmentField;
    private JButton updateButton;

    public ProfileUpdatePanel() { // Pass userId as a parameter to the constructor
      
        staffNoField = new JTextField(20);
        addressField = new JTextField(40);
        positionField = new JTextField(20);
        countryField = new JTextField(20);
        telephoneField = new JTextField(20); 
        departmentField = new JTextField(20);
        updateButton = new JButton("Update Profile");

        add(new JLabel("Name:"));
        add(staffNoField);

        add(new JLabel("Address:"));
        add(addressField);
        
        add(new JLabel("Position:"));
        add(positionField);
        
        add(new JLabel("Country:"));
        add(countryField);
        
        add(new JLabel("Telephone:"));
        add(telephoneField);
        
        add(new JLabel("Department Name:"));
        add(departmentField);

        add(updateButton);

        updateButton.addActionListener(e -> updateProfile());
    }

    public void updateProfile() {
        // Retrieve data from nameField and emailField
        String staffno = staffNoField.getText();
        String address = addressField.getText();
        String position = countryField.getText();
        String country = countryField.getText();
        String telephone = telephoneField.getText();
        String departmentName = departmentField.getText();

        String url = "jdbc:mysql://localhost:3306/lms";
        String username = "root";
        String password = "";
        
        try(Connection connection = DriverManager.getConnection(url, username, password)){
            String sql = "UPDATE technicalofficer SET address = ?, position = ?, country = ?, telephone = ?, department_name = ? WHERE staff_no = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            
            statement.setString(1, address);
            statement.setString(2, position);
            statement.setString(3, country);
            statement.setString(4, telephone);
            statement.setString(5, departmentName);
            statement.setString(6, staffno);
            
            int rowsInserted = statement.executeUpdate();
            if(rowsInserted > 0){
                JOptionPane.showMessageDialog(this, "Profile added successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add profile!");
            }
        } catch(SQLException ex){
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    
    
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Profile Update");
            ProfileUpdatePanel profilePanel = new ProfileUpdatePanel();
            
            frame.getContentPane().add(profilePanel);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
            
        });
    }
    
    
}
