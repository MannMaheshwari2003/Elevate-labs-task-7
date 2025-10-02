package com.elevatelabs.employee;

import java.util.*;

/**
 * Simple Employee Management System Demo (In-Memory)
 * This version works without database dependencies for demonstration
 */
public class SimpleEmployeeApp {
    
    private static List<Employee> employees = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;
    
    static {
        // Initialize with sample data
        employees.add(new Employee(nextId++, "John", "Doe", "john.doe@company.com", "Engineering", 75000.00, "Software Engineer"));
        employees.add(new Employee(nextId++, "Jane", "Smith", "jane.smith@company.com", "Marketing", 65000.00, "Marketing Manager"));
        employees.add(new Employee(nextId++, "Mike", "Johnson", "mike.johnson@company.com", "Sales", 55000.00, "Sales Representative"));
        employees.add(new Employee(nextId++, "Sarah", "Williams", "sarah.williams@company.com", "HR", 60000.00, "HR Specialist"));
        employees.add(new Employee(nextId++, "David", "Brown", "david.brown@company.com", "Engineering", 80000.00, "Senior Developer"));
    }
    
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Employee Database Management System");
        System.out.println("          (In-Memory Demo Version)");
        System.out.println("==========================================");
        System.out.println();
        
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
                case 7 -> displayStatistics();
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
    
    private static void displayMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add New Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. View Employee by ID");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Search Employees by Department");
        System.out.println("7. Display Statistics");
        System.out.println("8. Exit");
        System.out.println("===============================");
        System.out.print("Enter your choice (1-8): ");
    }
    
    private static int getChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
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
            
            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || 
                department.isEmpty() || position.isEmpty()) {
                System.out.println("Error: All fields are required!");
                return;
            }
            
            // Check for duplicate email
            if (employees.stream().anyMatch(emp -> emp.getEmail().equalsIgnoreCase(email))) {
                System.out.println("Error: Email already exists!");
                return;
            }
            
            Employee employee = new Employee(nextId++, firstName, lastName, email, department, salary, position);
            employees.add(employee);
            
            System.out.println("Employee added successfully!");
            System.out.println(employee.toDisplayString());
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid salary format. Please enter a valid number.");
        }
    }
    
    private static void viewAllEmployees() {
        System.out.println("\n========== ALL EMPLOYEES ==========");
        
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
    
    private static void viewEmployeeById() {
        System.out.println("\n========== VIEW EMPLOYEE BY ID ==========");
        
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Employee employee = employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
            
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
    
    private static void updateEmployee() {
        System.out.println("\n========== UPDATE EMPLOYEE ==========");
        
        try {
            System.out.print("Enter Employee ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Employee existingEmployee = employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
            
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
            
            // Check for duplicate email (excluding current employee)
            final String finalEmail = email;
            if (!finalEmail.equals(existingEmployee.getEmail()) && 
                employees.stream().anyMatch(emp -> emp.getEmail().equalsIgnoreCase(finalEmail))) {
                System.out.println("Error: Email already exists!");
                return;
            }
            
            existingEmployee.setFirstName(firstName);
            existingEmployee.setLastName(lastName);
            existingEmployee.setEmail(email);
            existingEmployee.setDepartment(department);
            existingEmployee.setPosition(position);
            existingEmployee.setSalary(salary);
            
            System.out.println("Employee updated successfully!");
            System.out.println(existingEmployee.toDisplayString());
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input format. Please enter valid numbers.");
        }
    }
    
    private static void deleteEmployee() {
        System.out.println("\n========== DELETE EMPLOYEE ==========");
        
        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            
            Employee employee = employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
            
            if (employee == null) {
                System.out.println("No employee found with ID: " + id);
                return;
            }
            
            System.out.println("Employee to be deleted:");
            System.out.println(employee.toDisplayString());
            
            System.out.print("Are you sure you want to delete this employee? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("yes") || confirmation.equals("y")) {
                employees.remove(employee);
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Deletion cancelled.");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid ID format. Please enter a valid number.");
        }
    }
    
    private static void searchEmployeesByDepartment() {
        System.out.println("\n========== SEARCH BY DEPARTMENT ==========");
        
        System.out.print("Enter Department Name: ");
        String department = scanner.nextLine().trim();
        
        if (department.isEmpty()) {
            System.out.println("Error: Department name cannot be empty!");
            return;
        }
        
        List<Employee> departmentEmployees = employees.stream()
            .filter(emp -> emp.getDepartment().equalsIgnoreCase(department))
            .toList();
        
        if (departmentEmployees.isEmpty()) {
            System.out.println("No employees found in department: " + department);
        } else {
            System.out.println("Employees in " + department + " department (" + departmentEmployees.size() + "):");
            System.out.println();
            
            for (Employee employee : departmentEmployees) {
                System.out.println(employee.toDisplayString());
            }
        }
    }
    
    private static void displayStatistics() {
        System.out.println("\n========== EMPLOYEE STATISTICS ==========");
        
        if (employees.isEmpty()) {
            System.out.println("No employees in the system.");
            return;
        }
        
        // Total employees
        System.out.println("Total Employees: " + employees.size());
        
        // Department-wise count
        Map<String, Long> departmentCount = employees.stream()
            .collect(java.util.stream.Collectors.groupingBy(
                Employee::getDepartment, 
                java.util.stream.Collectors.counting()
            ));
        
        System.out.println("\nDepartment-wise Employee Count:");
        departmentCount.forEach((dept, count) -> 
            System.out.println("  " + dept + ": " + count));
        
        // Salary statistics
        double avgSalary = employees.stream()
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);
        
        double maxSalary = employees.stream()
            .mapToDouble(Employee::getSalary)
            .max()
            .orElse(0.0);
        
        double minSalary = employees.stream()
            .mapToDouble(Employee::getSalary)
            .min()
            .orElse(0.0);
        
        System.out.println("\nSalary Statistics:");
        System.out.printf("  Average Salary: $%.2f%n", avgSalary);
        System.out.printf("  Highest Salary: $%.2f%n", maxSalary);
        System.out.printf("  Lowest Salary: $%.2f%n", minSalary);
        
        System.out.println("========================================");
    }
}
