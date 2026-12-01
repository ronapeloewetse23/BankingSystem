package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    // Using H2 in-memory database URL
    private static final String URL = "jdbc:h2:mem:bankingdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Initialize database schema tables
    public static void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Create Customer table
            String createCustomerTable = "CREATE TABLE IF NOT EXISTS customers (" +
                    "customer_id VARCHAR(50) PRIMARY KEY, " +
                    "first_name VARCHAR(50), " +
                    "surname VARCHAR(50), " +
                    "address VARCHAR(255))";
            stmt.execute(createCustomerTable);

            // Create Account table with foreign key reference
            String createAccountTable = "CREATE TABLE IF NOT EXISTS accounts (" +
                    "account_number VARCHAR(50) PRIMARY KEY, " +
                    "balance DOUBLE, " +
                    "branch VARCHAR(50), " +
                    "account_type VARCHAR(50), " +
                    "customer_id VARCHAR(50), " +
                    "FOREIGN KEY (customer_id) REFERENCES customers(customer_id))";
            stmt.execute(createAccountTable);
            
            System.out.println("Database schema initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }
}