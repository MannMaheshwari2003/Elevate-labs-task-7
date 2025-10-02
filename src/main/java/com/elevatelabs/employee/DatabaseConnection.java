package com.elevatelabs.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Database connection utility class for managing JDBC connections
 * Supports both MySQL and PostgreSQL databases
 */
public class DatabaseConnection {
    
    // Database configuration constants
    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String POSTGRESQL_URL = "jdbc:postgresql://localhost:5432/employee_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    
    // Database type enum
    public enum DatabaseType {
        MYSQL, POSTGRESQL
    }
    
    private static DatabaseType currentDbType = DatabaseType.MYSQL;
    
    /**
     * Establishes a connection to the database
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            Connection connection;
            
            switch (currentDbType) {
                case MYSQL:
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    connection = DriverManager.getConnection(MYSQL_URL, USERNAME, PASSWORD);
                    break;
                case POSTGRESQL:
                    Class.forName("org.postgresql.Driver");
                    connection = DriverManager.getConnection(POSTGRESQL_URL, USERNAME, PASSWORD);
                    break;
                default:
                    throw new SQLException("Unsupported database type");
            }
            
            // Disable auto-commit for transaction control
            connection.setAutoCommit(false);
            
            System.out.println("Successfully connected to " + currentDbType + " database!");
            return connection;
            
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC Driver not found: " + e.getMessage());
        }
    }
    
    /**
     * Closes the database connection
     * @param connection Connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed successfully!");
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            }
        }
    }
    
    /**
     * Sets the database type to use
     * @param dbType Database type (MySQL or PostgreSQL)
     */
    public static void setDatabaseType(DatabaseType dbType) {
        currentDbType = dbType;
    }
    
    /**
     * Gets the current database type
     * @return Current database type
     */
    public static DatabaseType getCurrentDatabaseType() {
        return currentDbType;
    }
    
    /**
     * Tests the database connection
     * @return true if connection is successful, false otherwise
     */
    public static boolean testConnection() {
        try (Connection connection = getConnection()) {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
            return false;
        }
    }
}
