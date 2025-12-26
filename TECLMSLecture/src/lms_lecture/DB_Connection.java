/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms_lecture;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author DUVINDU
 */
public class DB_Connection {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/teclms_new";
    private static final String USERNAME = "root";
    private static final String PASSWORD = System.getProperty("db.password", "");

    public Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException ex) {
            System.out.println("JDBC Driver not found: " + ex.getMessage());
        } catch (SQLException es) {
            System.out.println("Failed to connect to the database: " + es.getMessage());
        }

        return conn;
    }
}
