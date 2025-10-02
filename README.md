# Employee Database Management System

A comprehensive Java JDBC application for managing employee data with full CRUD (Create, Read, Update, Delete) operations. This project demonstrates best practices in JDBC programming, database connectivity, and SQL injection prevention.

## 🎯 Project Overview

This application provides a console-based interface for managing employee information in a database. It supports both MySQL and PostgreSQL databases and includes robust error handling and transaction management.

## 🚀 Features

- **Full CRUD Operations**: Create, Read, Update, and Delete employee records
- **Database Support**: Compatible with both MySQL and PostgreSQL
- **SQL Injection Prevention**: Uses PreparedStatement for secure database operations
- **Transaction Management**: Proper commit/rollback handling
- **Error Handling**: Comprehensive SQL exception handling
- **Connection Management**: Proper database connection lifecycle management
- **Search Functionality**: Search employees by department
- **User-Friendly Interface**: Console-based menu system

## 🛠️ Technologies Used

- **Java 11+**: Core programming language
- **JDBC**: Java Database Connectivity API
- **MySQL**: MySQL Connector/J 8.0.33
- **PostgreSQL**: PostgreSQL JDBC Driver 42.6.0
- **Maven**: Dependency management and build tool

## 📋 Prerequisites

- Java 11 or higher
- Maven 3.6+
- MySQL 8.0+ or PostgreSQL 12+
- IDE (VS Code, IntelliJ IDEA, or Eclipse)

## 🗄️ Database Setup

### MySQL Setup
1. Install MySQL Server
2. Create database:
   ```sql
   CREATE DATABASE employee_db;
   ```
3. Update connection details in `DatabaseConnection.java`:
   ```java
   private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/employee_db";
   private static final String USERNAME = "your_username";
   private static final String PASSWORD = "your_password";
   ```

### PostgreSQL Setup
1. Install PostgreSQL
2. Create database:
   ```sql
   CREATE DATABASE employee_db;
   ```
3. Update connection details in `DatabaseConnection.java`:
   ```java
   private static final String POSTGRESQL_URL = "jdbc:postgresql://localhost:5432/employee_db";
   private static final String USERNAME = "your_username";
   private static final String PASSWORD = "your_password";
   ```

## 🏗️ Project Structure

```
src/
├── main/
│   └── java/
│       └── com/
│           └── elevatelabs/
│               └── employee/
│                   ├── DatabaseConnection.java    # Database connection management
│                   ├── Employee.java              # Employee model class
│                   ├── EmployeeDAO.java           # Data Access Object for CRUD operations
│                   └── EmployeeApp.java           # Main application class
├── database_setup.sql                             # Database schema and sample data
├── pom.xml                                        # Maven configuration
└── README.md                                      # Project documentation
```

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd employee-database-app
```

### 2. Configure Database
- Update database connection details in `DatabaseConnection.java`
- Run the `database_setup.sql` script to create tables and sample data

### 3. Build the Project
```bash
mvn clean compile
```

### 4. Run the Application
```bash
mvn exec:java
```

## 📖 Usage Guide

### Main Menu Options

1. **Add New Employee**: Create a new employee record
2. **View All Employees**: Display all employees in the database
3. **View Employee by ID**: Retrieve a specific employee by ID
4. **Update Employee**: Modify existing employee information
5. **Delete Employee**: Remove an employee from the database
6. **Search Employees by Department**: Find employees by department
7. **Test Database Connection**: Verify database connectivity
8. **Exit**: Close the application

### Sample Employee Data
The application comes with pre-loaded sample data including employees from various departments like Engineering, Marketing, Sales, HR, Finance, and Operations.

## 🔧 Key JDBC Concepts Demonstrated

### 1. Connection Management
- Proper connection establishment and closure
- Connection pooling concepts
- Auto-commit control for transactions

### 2. PreparedStatement Usage
- SQL injection prevention
- Parameter binding
- Batch operations support

### 3. ResultSet Handling
- Data retrieval and mapping
- Cursor management
- Resource cleanup

### 4. Exception Handling
- SQLException handling
- Specific error code interpretation
- Graceful error recovery

### 5. Transaction Management
- Commit and rollback operations
- Transaction boundaries
- Data consistency

## 🛡️ Security Features

- **SQL Injection Prevention**: All queries use PreparedStatement
- **Input Validation**: Comprehensive input validation
- **Error Handling**: Secure error messages without sensitive information
- **Connection Security**: Proper credential management

## 🧪 Testing

### Database Connection Test
The application includes a built-in database connection test feature to verify connectivity before performing operations.

### Sample Operations
```java
// Add employee
Employee emp = new Employee("John", "Doe", "john@company.com", 
                           "Engineering", 75000.0, "Developer");
employeeDAO.addEmployee(emp);

// Retrieve all employees
List<Employee> employees = employeeDAO.getAllEmployees();

// Update employee
emp.setSalary(80000.0);
employeeDAO.updateEmployee(emp);

// Delete employee
employeeDAO.deleteEmployee(emp.getId());
```

## 📚 Interview Questions Covered

This project addresses key JDBC interview questions:

1. **What is JDBC?** - Demonstrated through database connectivity
2. **What is PreparedStatement?** - Used throughout for secure queries
3. **Difference between Statement and PreparedStatement?** - PreparedStatement used for security
4. **How do you handle SQL exceptions?** - Comprehensive exception handling
5. **How to prevent SQL Injection?** - PreparedStatement with parameter binding
6. **What is JDBC DriverManager?** - Used for connection management
7. **How to close connections?** - Proper resource management with try-with-resources
8. **What is a ResultSet?** - Used for data retrieval and mapping
9. **What is auto-commit in JDBC?** - Disabled for transaction control
10. **How to connect Java to MySQL?** - Complete connection implementation

## 🐛 Troubleshooting

### Common Issues

1. **Connection Failed**
   - Verify database server is running
   - Check connection URL, username, and password
   - Ensure database exists

2. **ClassNotFoundException**
   - Verify JDBC driver is in classpath
   - Check Maven dependencies

3. **SQL Syntax Errors**
   - Ensure database-specific syntax is used
   - Check table creation script

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is created for educational purposes as part of the Elevate Labs Java Developer Internship program.

## 👨‍💻 Author

Created as part of Task 7: Java JDBC - Employee Database App
**Elevate Labs & MSME, Govt. of India**

---

**Key Learning Outcomes:**
- Mastered Java Database Connectivity (JDBC)
- Implemented secure database operations
- Learned transaction management
- Understood SQL injection prevention
- Gained experience with both MySQL and PostgreSQL
