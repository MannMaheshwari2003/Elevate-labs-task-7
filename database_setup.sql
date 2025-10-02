-- Employee Database Setup Script
-- This script creates the database and table for the Employee Management System
-- Supports both MySQL and PostgreSQL

-- For MySQL
-- CREATE DATABASE IF NOT EXISTS employee_db;
-- USE employee_db;

-- For PostgreSQL
-- CREATE DATABASE employee_db;

-- Create employees table (works for both MySQL and PostgreSQL)
CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,  -- For MySQL
    -- id SERIAL PRIMARY KEY,           -- For PostgreSQL (uncomment this and comment above line)
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10,2) NOT NULL,
    position VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data for testing
INSERT INTO employees (first_name, last_name, email, department, salary, position) VALUES
('John', 'Doe', 'john.doe@company.com', 'Engineering', 75000.00, 'Software Engineer'),
('Jane', 'Smith', 'jane.smith@company.com', 'Marketing', 65000.00, 'Marketing Manager'),
('Mike', 'Johnson', 'mike.johnson@company.com', 'Sales', 55000.00, 'Sales Representative'),
('Sarah', 'Williams', 'sarah.williams@company.com', 'HR', 60000.00, 'HR Specialist'),
('David', 'Brown', 'david.brown@company.com', 'Engineering', 80000.00, 'Senior Developer'),
('Emily', 'Davis', 'emily.davis@company.com', 'Finance', 70000.00, 'Financial Analyst'),
('Robert', 'Wilson', 'robert.wilson@company.com', 'Operations', 58000.00, 'Operations Manager'),
('Lisa', 'Anderson', 'lisa.anderson@company.com', 'Engineering', 72000.00, 'DevOps Engineer');

-- Display the created table structure
DESCRIBE employees;

-- Display sample data
SELECT * FROM employees;
