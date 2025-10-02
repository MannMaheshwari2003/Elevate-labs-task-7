package com.elevatelabs.employee;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for Employee Database Management System
 * Provides a console-based interface for CRUD operations
 */
public class EmployeeApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeDAO employeeDAO = new EmployeeDAO();
    
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Employee Database Management System");
        System.out.println("==========================================");
        System.out.println();
        
        // Initialize database connection and create table
        if (!initializeDatabase()) {
            System.err.println("Failed to initialize database. Exiting...");
            return;
        }
        
        // Main application loop
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> viewEmployeeById();
                case 4 -> updateEmployee();
                case 5 -> deleteEmployee();
                case 6 -> searchEmployeesByDepartment();
                case 7 -> testDatabaseConnection();
                case 8 -> running = false;
                default -> System.out.println("Invalid choice! Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        System.out.println("Thank you for using Employee Database Management System!");
        scanner.close();
    }
    
    /**
     * Initializes the database connection and creates the employees table
     * @return true if successful, false otherwise
     */
    private static boolean initializeDatabase() {
        try {
            System.out.println("Initializing database connection...");
            
            // Test connection
            if (!DatabaseConnection.testConnection()) {
                System.err.println("Failed to connect to database. Please check your database configuration.");
                return false;
            }
            
            // Create table
            try (Connection connection = DatabaseConnection.getConnection()) {
                EmployeeDAO.createTable(connection);
                connection.commit();
            }
            
            return true;
            
        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Displays the main menu options
     */
    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add New Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. View Employee by ID");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Search Employees by Department");
        System.out.println("7. Test Database Connection");
        System.out.println("8. Exit");
        System.out.println("===============================");
        System.out.print("Enter your choice (1-8): ");
    }
    
    /**
     * Gets user choice from input
     * @return User's choice as integer
     */
    private static int getChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }
    
    /**
     * Adds a new employee to the database
     */
    private static void addEmployee() {
        System.out.println("\n========== ADD NEW EMPLOYEE ==========");
        
        try {
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine().trim();
            
            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine().trim();
            
            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();
            
            System.out.print("Enter Department: ");
            String department = scanner.nextLine().trim();
            
            System.out.print("Enter Position: ");
            String position = scanner.nextLine().trim();
            
            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(scanner.nextLine().trim());
            
            // Validate input
            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || 
                department.isEmpty() || position.isEmpty()) {
                System.out.println("Error: All fields are required!");
                return;
            }
            
            Employee employee = new Employee(firstName, lastName, email, department, salary, position);
            
            if (employeeDAO.addEmployee(employee)) {
                System.out.println("Employee added successfully!");
                System.out.println(employee.toDisplayString());
            } else {
                System.out.println("Failed to add employee. Please try again.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid salary format. Please enter a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Displays all employees in the database
     */
    private static void viewAllEmployees() {
        System.out.println("\n========== ALL EMPLOYEES ==========");
        
        List<Employee> employees = employeeDAO.getAllEmployees();
        
        if (employees.isEmpty()) {
            System.out.println("No employees found in the database.");
        } else {
            System.out.println("Total employees: " + employees.size());
            System.out.println();
            
            for (Employee employee : employees) {
                System.out.println(employee.toDisplayString());
            }
        }
    }
    
    /**
     * Displays a specific employee by ID
     */
    private static void viewEmployeeById() {
        System.out.println("\n========== VIEW EMPLOYEE BY ID ==========");
        
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Employee employee = employeeDAO.getEmployeeById(id);
            
            if (employee != null) {
                System.out.println("\nEmployee Details:");
                System.out.println(employee.toDisplayString());
            } else {
                System.out.println("No employee found with ID: " + id);
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format. Please enter a valid number.");
        }
    }
    
    /**
     * Updates an existing employee
     */
    private static void updateEmployee() {
        System.out.println("\n========== UPDATE EMPLOYEE ==========");
        
        try {
            System.out.print("Enter Employee ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Employee existingEmployee = employeeDAO.getEmployeeById(id);
            
            if (existingEmployee == null) {
                System.out.println("No employee found with ID: " + id);
                return;
            }
            
            System.out.println("Current employee details:");
            System.out.println(existingEmployee.toDisplayString());
            System.out.println("\nEnter new details (press Enter to keep current value):");
            
            System.out.print("First Name [" + existingEmployee.getFirstName() + "]: ");
            String firstName = scanner.nextLine().trim();
            if (firstName.isEmpty()) firstName = existingEmployee.getFirstName();
            
            System.out.print("Last Name [" + existingEmployee.getLastName() + "]: ");
            String lastName = scanner.nextLine().trim();
            if (lastName.isEmpty()) lastName = existingEmployee.getLastName();
            
            System.out.print("Email [" + existingEmployee.getEmail() + "]: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) email = existingEmployee.getEmail();
            
            System.out.print("Department [" + existingEmployee.getDepartment() + "]: ");
            String department = scanner.nextLine().trim();
            if (department.isEmpty()) department = existingEmployee.getDepartment();
            
            System.out.print("Position [" + existingEmployee.getPosition() + "]: ");
            String position = scanner.nextLine().trim();
            if (position.isEmpty()) position = existingEmployee.getPosition();
            
            System.out.print("Salary [" + existingEmployee.getSalary() + "]: ");
            String salaryInput = scanner.nextLine().trim();
            double salary = salaryInput.isEmpty() ? existingEmployee.getSalary() : 
                           Double.parseDouble(salaryInput);
            
            Employee updatedEmployee = new Employee(id, firstName, lastName, email, 
                                                   department, salary, position);
            
            if (employeeDAO.updateEmployee(updatedEmployee)) {
                System.out.println("Employee updated successfully!");
                System.out.println(updatedEmployee.toDisplayString());
            } else {
                System.out.println("Failed to update employee. Please try again.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input format. Please enter valid numbers.");
        }
    }
    
    /**
     * Deletes an employee from the database
     */
    private static void deleteEmployee() {
        System.out.println("\n========== DELETE EMPLOYEE ==========");
        
        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Employee employee = employeeDAO.getEmployeeById(id);
            
            if (employee == null) {
                System.out.println("No employee found with ID: " + id);
                return;
            }
            
            System.out.println("Employee to be deleted:");
            System.out.println(employee.toDisplayString());
            
            System.out.print("Are you sure you want to delete this employee? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("yes") || confirmation.equals("y")) {
                if (employeeDAO.deleteEmployee(id)) {
                    System.out.println("Employee deleted successfully!");
                } else {
                    System.out.println("Failed to delete employee. Please try again.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format. Please enter a valid number.");
        }
    }
    
    /**
     * Searches employees by department
     */
    private static void searchEmployeesByDepartment() {
        System.out.println("\n========== SEARCH BY DEPARTMENT ==========");
        
        System.out.print("Enter Department Name: ");
        String department = scanner.nextLine().trim();
        
        if (department.isEmpty()) {
            System.out.println("Error: Department name cannot be empty!");
            return;
        }
        
        List<Employee> employees = employeeDAO.getEmployeesByDepartment(department);
        
        if (employees.isEmpty()) {
            System.out.println("No employees found in department: " + department);
        } else {
            System.out.println("Employees in " + department + " department (" + employees.size() + "):");
            System.out.println();
            
            for (Employee employee : employees) {
                System.out.println(employee.toDisplayString());
            }
        }
    }
    
    /**
     * Tests the database connection
     */
    private static void testDatabaseConnection() {
        System.out.println("\n========== DATABASE CONNECTION TEST ==========");
        
        if (DatabaseConnection.testConnection()) {
            System.out.println("✓ Database connection is successful!");
            System.out.println("Database Type: " + DatabaseConnection.getCurrentDatabaseType());
        } else {
            System.out.println("✗ Database connection failed!");
            System.out.println("Please check your database configuration and ensure the database server is running.");
        }
    }
}
