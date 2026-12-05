-- schema.sql
-- Create the company database and its tables.

CREATE DATABASE IF NOT EXISTS company_db;
USE company_db;

CREATE TABLE IF NOT EXISTS departments (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL,
    location VARCHAR(50)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS employees (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(50) NOT NULL,
    age INT,
    salary DECIMAL(10,2),
    dept_id INT,
    hire_date DATE,
    CONSTRAINT fk_employees_department
        FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
) ENGINE=InnoDB;
