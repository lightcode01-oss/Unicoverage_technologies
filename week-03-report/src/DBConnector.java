import java.sql.*;

public class DBConnector {
    public static void main(String[] args) {
        // Note: You need the MySQL Connector JAR in your classpath to run this successfully.
        String url = "jdbc:mysql://localhost:3306/food_app_db";
        String user = "root";
        String password = "password123";

        System.out.println("Attempting to connect to database...");
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("Connected to the database successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Connection Failed! (This is expected if your DB is not running).");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
