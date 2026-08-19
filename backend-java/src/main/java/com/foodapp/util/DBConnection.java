package com.foodapp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.foodapp.exception.DatabaseException;

/**
 * Utility class for establishing and managing database connections
 * in the Food Delivery Application architecture.
 * Configured to dynamically load database parameters from environment variables
 * with secure default fallbacks for local execution.
 */
public class DBConnection {
    private static final String URL = System.getenv("DB_URL") != null 
        ? System.getenv("DB_URL") 
        : "jdbc:mysql://localhost:3306/food_app_db";

    private static final String USER = System.getenv("DB_USER") != null 
        ? System.getenv("DB_USER") 
        : "root";

    private static final String PASSWORD = System.getenv("DB_PASSWORD") != null 
        ? System.getenv("DB_PASSWORD") 
        : "password123";

    private DBConnection() {
        // Private constructor to enforce utility class design pattern
    }

    /**
     * Obtains a Connection object to the database.
     * @return Connection instance
     * @throws DatabaseException wrapped exception on failure
     */
    public static Connection getConnection() throws DatabaseException {
        try {
            // Load Driver explicitly for JDBC compatibility
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new DatabaseException("MySQL JDBC Driver not found in classpath.", e);
        } catch (SQLException e) {
            throw new DatabaseException("Failed to connect to Database at " + URL, e);
        }
    }

    /**
     * Helper to safely close JDBC connection.
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
