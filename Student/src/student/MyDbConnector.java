/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Genshin
 */
public class MyDbConnector {
    
    private static final String URL = "jdbc:mysql://localhost:3306/teclms_new";
    private static final String USER = "root";
    private static final String PASS = System.getProperty("db.password", "");
    
    private Connection mycon = null;
    
    private void registerMyConnection() throws ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Successfully registered...");
    }
    
    public Connection getMyConnection() throws ClassNotFoundException {
        registerMyConnection();
        
        try {
            mycon = DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
        
        return mycon;
    }
}