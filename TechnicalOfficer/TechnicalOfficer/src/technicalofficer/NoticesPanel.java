package technicalofficer;


import javax.swing.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class NoticesPanel extends JPanel {
    JTextArea noticesArea;
    
    public NoticesPanel() {
        noticesArea = new JTextArea(20, 40);
        noticesArea.setEditable(false);
        
        add(new JScrollPane(noticesArea));
        
        loadNotices();
    }
    
    public void loadNotices() {
        // Database connection
        String url = "jdbc:mysql://localhost:3306/lms";
        String username = "root";
        String password = "";
        
        String sql = "SELECT notice FROM notices";
        
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            noticesArea.setText("");
            
            while (resultSet.next()) {
                String notice = resultSet.getString("notice");
                noticesArea.append(notice + "\n");
            }
         
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }                         
    }
    
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Notices");
            
            NoticesPanel notices = new NoticesPanel();
            
            frame.getContentPane().add(notices);
            
            // Set frame properties
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
        });
    }
    
}

