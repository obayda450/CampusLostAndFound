package storage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import models.Item;
import models.User;

public class DatabaseHandler {
    // The database file will be created in your project root folder
    private static final String URL = "jdbc:sqlite:amanah_data.db";

    /**
     * Establishes a connection to the SQLite database.
     */
    public static Connection connect() {
        try {
            Class.forName("org.sqlite.JDBC");
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            System.out.println("Connection failed: " + e.getMessage());
            return null;
        }
    }

    /**
     * Creates the necessary tables if they do not exist.
     * This should be called in your Main class's main method.
     */
    public static void setupDatabase() {
        String userTable = "CREATE TABLE IF NOT EXISTS users ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT,"
                + "password TEXT,"
                + "phone TEXT"
                + ");";

        String itemTable = "CREATE TABLE IF NOT EXISTS items ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "location TEXT,"
                + "description TEXT,"
                + "date TEXT,"
                + "time TEXT,"
                + "imagePath TEXT,"
                + "status TEXT,"
                + "userId INTEGER,"
                + "userPhone TEXT"
                + ");";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            if (conn != null) {
                stmt.execute(userTable);
                stmt.execute(itemTable);
                System.out.println("Amanah Database initialized successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Setup Error: " + e.getMessage());
        }
    }

    // --- USER METHODS ---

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

    public static User validateLogin(String phone, String password) {
        String sql = "SELECT * FROM users WHERE phone = ? AND password = ?";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, phone);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                // Returns a User object to be stored in UserSession
                return new User(
                    rs.getInt("id"), 
                    rs.getString("name"), 
                    rs.getString("password"), 
                    rs.getString("phone")
                );
            }
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
        return null;
    }

    // --- ITEM / REPORT METHODS ---

    public static boolean insertItem(Item item) {
        String sql = "INSERT INTO items(name, location, description, date, time, imagePath, status, userId, userPhone) VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getName());
            pstmt.setString(2, item.getLocation());
            pstmt.setString(3, item.getDescription());
            pstmt.setString(4, item.getDate());
            pstmt.setString(5, item.getTime());

            pstmt.setString(6, (item.getImagePath() == null) ? "" : item.getImagePath());

            pstmt.setString(7, item.getStatus());
            pstmt.setInt(8, item.getUserId());
            pstmt.setString(9, item.getUserPhone()); // Added reporterPhone

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Detailed Database Error: " + e.getMessage());
            e.printStackTrace(); 
            return false;
        }
    }

    public static List<Item> getAllItems() {
        List<Item> list = new ArrayList<>();
        String sql = "SELECT * FROM items ORDER BY id DESC";
        try (Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Item(
                    rs.getInt("id"), 
                    rs.getString("name"), 
                    rs.getString("location"), 
                    rs.getString("description"), 
                    rs.getString("date"), 
                    rs.getString("time"), 
                    rs.getString("imagePath"), 
                    rs.getString("status"),  
                    rs.getString("reporterPhone"), // Fetched from DB
                    rs.getInt("userId")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Fetch Items Error: " + e.getMessage());
        }
        return list;
    }
    
    public static List<Item> getUserReports(int userId) {
        List<Item> list = new ArrayList<>();
        String sql = "SELECT * FROM items WHERE userId = ? ORDER BY id DESC";

        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(new Item(
                    rs.getInt("id"), 
                    rs.getString("name"), 
                    rs.getString("location"), 
                    rs.getString("description"), 
                    rs.getString("date"), 
                    rs.getString("time"), 
                    rs.getString("imagePath"), 
                    rs.getString("status"),
                    rs.getString("reporterPhone"), // Fetched from DB
                    rs.getInt("userId")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Fetch User Reports Error: " + e.getMessage());
        }
        return list;
    }
}