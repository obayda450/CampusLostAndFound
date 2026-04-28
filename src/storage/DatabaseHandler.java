/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package storage;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHandler {
    // This creates the database file in your project folder
    private static final String URL = "jdbc:sqlite:amanah_data.db";

    public static Connection connect() {
        try {
            // Using the String method to avoid "Package not found" errors
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }

    public static void setupDatabase() {
        // SQL for our three tables
        String userTable = "CREATE TABLE IF NOT EXISTS users ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT,"
                + "password TEXT,"
                + "email TEXT,"
                + "phone TEXT"
                + ");";

        String itemTable = "CREATE TABLE IF NOT EXISTS items ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "location TEXT,"
                + "date TEXT,"
                + "imagePath TEXT"
                + ");";

        String reportTable = "CREATE TABLE IF NOT EXISTS reports ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "itemName TEXT,"
                + "category TEXT,"
                + "date TEXT,"
                + "status TEXT"
                + ");";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            if (conn != null) {
                stmt.execute(userTable);
                stmt.execute(itemTable);
                stmt.execute(reportTable);
                System.out.println("Amanah Database initialized successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Setup Error: " + e.getMessage());
        }
    }
    
    public static boolean addUser(String name, String phone, String password) {
    String sql = "INSERT INTO users(name, phone, password) VALUES(?,?,?)";
    try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, name);
        pstmt.setString(2, phone);
        pstmt.setString(3, password);
        pstmt.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println("Signup Error: " + e.getMessage());
        return false;
    }
}

    public static boolean validateLogin(String username, String password) {
    String sql = "SELECT * FROM users WHERE name = ? AND password = ?";
    try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, username);
        pstmt.setString(2, password);
        ResultSet rs = pstmt.executeQuery();
        return rs.next(); // Returns true if a match is found
    } catch (SQLException e) {
        System.out.println("Login Error: " + e.getMessage());
        return false;
    }
}
}