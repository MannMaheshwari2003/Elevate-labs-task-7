package com.elevatelabs.employee;

/**
 * Employee model class representing an employee entity
 */
public class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private double salary;
    private String position;
    
    // Default constructor
    public Employee() {}
    
    // Constructor without ID (for creating new employees)
    public Employee(String firstName, String lastName, String email, 
                   String department, double salary, String position) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.position = position;
    }
    
    // Full constructor with ID
    public Employee(int id, String firstName, String lastName, String email, 
                   String department, double salary, String position) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.position = position;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    public String getPosition() {
        return position;
    }
    
    public void setPosition(String position) {
        this.position = position;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Employee{id=%d, firstName='%s', lastName='%s', email='%s', " +
            "department='%s', salary=%.2f, position='%s'}",
            id, firstName, lastName, email, department, salary, position
        );
    }
    
    /**
     * Returns a formatted string for display purposes
     * @return Formatted employee information
     */
    public String toDisplayString() {
        return String.format(
            "ID: %d\n" +
            "Name: %s %s\n" +
            "Email: %s\n" +
            "Department: %s\n" +
            "Position: %s\n" +
            "Salary: $%.2f\n" +
            "----------------------------------------",
            id, firstName, lastName, email, department, position, salary
        );
    }
}
