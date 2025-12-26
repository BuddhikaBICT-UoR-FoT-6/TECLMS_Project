package technicalofficer;

import javax.swing.*;
import java.sql.*;
import java.util.Vector;

public class TimetablesPanel extends JPanel {
    private JTextArea semesterArea;
    private JTextArea yearArea;
    private JComboBox<String> activityTypeComboBox;
    private JTextArea timetableArea;
    
    public TimetablesPanel(){
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // panel layout
        
        semesterArea = new JTextArea(1, 20);
        yearArea = new JTextArea(1, 20);
        timetableArea = new JTextArea(20, 40);
        timetableArea.setEditable(false);
        
        // Vector content combo box
        Vector<String> activityTypes = new Vector<>();
        activityTypes.add("Lecture");
        activityTypes.add("Lab");
        activityTypes.add("Both");
        activityTypeComboBox = new JComboBox<>(activityTypes);
        
        add(new JLabel("Semester:"));
        add(semesterArea);
        
        add(new JLabel("Year:"));
        add(yearArea);
        
        add(new JLabel("Activity Type:"));
        add(activityTypeComboBox);
        
        add(new JLabel("Timetable"));
        add(new JScrollPane(timetableArea));
        
        // Timetable button
        JButton loadButton = new JButton("Load Timetable");
        loadButton.addActionListener(e -> loadTimetables());
        add(loadButton);
           
    }
    
   private void loadTimetables(){
       String semester = semesterArea.getText().trim();
       int year = Integer.parseInt(yearArea.getText().trim());
       String activityType = (String) activityTypeComboBox.getSelectedItem();
       
       // set db connection
       String url = "jdbc:mysql://localhost:3306/lms";
       String username = "root";
       String password = "";
       
       String sql = "SELECT * FROM timetable WHERE semester = ? AND year = ? AND activity_type ";
       
       if(activityType.equals("Both")){
           sql += "IN ('Lecture', 'Lab')";
       } else {
           sql += "= ?";
       }
       
       try(Connection connection = DriverManager.getConnection(url, username, password);
           PreparedStatement statement = connection.prepareStatement(sql)){
           
           // query parameters
           statement.setString(1, semester);
           statement.setInt(2, year);
           
           if(!activityType.equals("Both")){
               statement.setString(3, activityType);
           }
           
           try(ResultSet resultSet = statement.executeQuery()){
               timetableArea.setText("");
               
               while(resultSet.next()){
                   String courseCode = resultSet.getString("course_code");
                   String day = resultSet.getString("day");
                   String time = resultSet.getString("time");
                   int slot = resultSet.getInt("slot");
                   
                   timetableArea.append("Course Code: " + courseCode + "\n");
                   timetableArea.append("Day: " + day + "\n");
                   timetableArea.append("Time: " + time + "\n");
                   timetableArea.append("Slot: " + slot + "\n\n");
                   
               }    
           }
       
       } catch(SQLException ex){
           ex.printStackTrace();
           JOptionPane.showMessageDialog(this, "An error occurred while loading time tables!");
       
       }      
   } 
   
   
   public static void main(String[] args){
       SwingUtilities.invokeLater(() -> {
           JFrame frame = new JFrame("Timetables");
           TimetablesPanel timetablesPanel = new TimetablesPanel();
           
           frame.getContentPane().add(timetablesPanel);
           frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
           frame.pack();
           frame.setVisible(true);
       
       });
   
   }
   
   
}
