package com.elevatelabs.employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) class for Employee entity
 * Implements CRUD operations using JDBC and PreparedStatement
 */
public class EmployeeDAO {
    
    /**
     * Creates the employees table if it doesn't exist
     * @param connection Database connection
     * @throws SQLException if table creation fails
     */
    public static void createTable(Connection connection) throws SQLException {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS employees (
                id INT AUTO_INCREMENT PRIMARY KEY,
                first_name VARCHAR(50) NOT NULL,
                last_name VARCHAR(50) NOT NULL,
                email VARCHAR(100) UNIQUE NOT NULL,
                department VARCHAR(50) NOT NULL,
                salary DECIMAL(10,2) NOT NULL,
                position VARCHAR(50) NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;
        
        try (PreparedStatement statement = connection.prepareStatement(createTableSQL)) {
            statement.executeUpdate();
            System.out.println("Employee table created successfully!");
        }
    }
    
    /**
     * Adds a new employee to the database
     * @param employee Employee object to add
     * @return true if successful, false otherwise
     */
    public boolean addEmployee(Employee employee) {
        String insertSQL = """
            INSERT INTO employees (first_name, last_name, email, department, salary, position)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            
            // Set parameters using PreparedStatement to prevent SQL injection
            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setString(3, employee.getEmail());
            statement.setString(4, employee.getDepartment());
            statement.setDouble(5, employee.getSalary());
            statement.setString(6, employee.getPosition());
            
            int rowsAffected = statement.executeUpdate();
            
            if (rowsAffected > 0) {
                // Get the generated ID
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        employee.setId(generatedKeys.getInt(1));
                    }
                }
                
                connection.commit();
                System.out.println("Employee added successfully with ID: " + employee.getId());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
            handleSQLException(e);
        }
        
        return false;
    }
    
    /**
     * Retrieves all employees from the database
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String selectSQL = "SELECT * FROM employees ORDER BY id";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(selectSQL);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                Employee employee = mapResultSetToEmployee(resultSet);
                employees.add(employee);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving employees: " + e.getMessage());
            handleSQLException(e);
        }
        
        return employees;
    }
    
    /**
     * Retrieves an employee by ID
     * @param id Employee ID
     * @return Employee object or null if not found
     */
    public Employee getEmployeeById(int id) {
        String selectSQL = "SELECT * FROM employees WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(selectSQL)) {
            
            statement.setInt(1, id);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToEmployee(resultSet);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving employee by ID: " + e.getMessage());
            handleSQLException(e);
        }
        
        return null;
    }
    
    /**
     * Updates an existing employee
     * @param employee Employee object with updated information
     * @return true if successful, false otherwise
     */
    public boolean updateEmployee(Employee employee) {
        String updateSQL = """
            UPDATE employees 
            SET first_name = ?, last_name = ?, email = ?, department = ?, salary = ?, position = ?
            WHERE id = ?
            """;
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(updateSQL)) {
            
            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setString(3, employee.getEmail());
            statement.setString(4, employee.getDepartment());
            statement.setDouble(5, employee.getSalary());
            statement.setString(6, employee.getPosition());
            statement.setInt(7, employee.getId());
            
            int rowsAffected = statement.executeUpdate();
            
            if (rowsAffected > 0) {
                connection.commit();
                System.out.println("Employee updated successfully!");
                return true;
            } else {
                System.out.println("No employee found with ID: " + employee.getId());
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
            handleSQLException(e);
        }
        
        return false;
    }
    
    /**
     * Deletes an employee by ID
     * @param id Employee ID to delete
     * @return true if successful, false otherwise
     */
    public boolean deleteEmployee(int id) {
        String deleteSQL = "DELETE FROM employees WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(deleteSQL)) {
            
            statement.setInt(1, id);
            
            int rowsAffected = statement.executeUpdate();
            
            if (rowsAffected > 0) {
                connection.commit();
                System.out.println("Employee deleted successfully!");
                return true;
            } else {
                System.out.println("No employee found with ID: " + id);
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
            handleSQLException(e);
        }
        
        return false;
    }
    
    /**
     * Searches employees by department
     * @param department Department name to search for
     * @return List of employees in the specified department
     */
    public List<Employee> getEmployeesByDepartment(String department) {
        List<Employee> employees = new ArrayList<>();
        String selectSQL = "SELECT * FROM employees WHERE department = ? ORDER BY id";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(selectSQL)) {
            
            statement.setString(1, department);
            
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Employee employee = mapResultSetToEmployee(resultSet);
                    employees.add(employee);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving employees by department: " + e.getMessage());
            handleSQLException(e);
        }
        
        return employees;
    }
    
    /**
     * Maps a ResultSet row to an Employee object
     * @param resultSet ResultSet containing employee data
     * @return Employee object
     * @throws SQLException if mapping fails
     */
    private Employee mapResultSetToEmployee(ResultSet resultSet) throws SQLException {
        return new Employee(
            resultSet.getInt("id"),
            resultSet.getString("first_name"),
            resultSet.getString("last_name"),
            resultSet.getString("email"),
            resultSet.getString("department"),
            resultSet.getDouble("salary"),
            resultSet.getString("position")
        );
    }
    
    /**
     * Handles SQL exceptions with detailed error information
     * @param e SQLException to handle
     */
    private void handleSQLException(SQLException e) {
        System.err.println("SQL State: " + e.getSQLState());
        System.err.println("Error Code: " + e.getErrorCode());
        System.err.println("Message: " + e.getMessage());
        
        // Handle specific SQL exceptions
        if (e.getErrorCode() == 1062) { // MySQL duplicate entry error
            System.err.println("Duplicate email address. Please use a different email.");
        } else if (e.getErrorCode() == 1452) { // MySQL foreign key constraint error
            System.err.println("Referenced record does not exist.");
        }
    }
}
