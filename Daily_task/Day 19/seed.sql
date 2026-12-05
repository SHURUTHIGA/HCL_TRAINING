-- seed.sql
USE company_db;

-- Clear child rows before parent rows so the script can be rerun safely.
DELETE FROM employees;
DELETE FROM departments;

INSERT INTO departments (dept_id, dept_name, location) VALUES
(1, 'IT', 'Bangalore'),
(2, 'HR', 'Chennai'),
(3, 'Finance', 'Mumbai'),
(4, 'Marketing', 'Hyderabad'),
(5, 'Sales', 'Kochi');

INSERT INTO employees
    (emp_id, emp_name, age, salary, dept_id, hire_date)
VALUES
(101,'Arun',24,35000,1,'2023-01-10'),
(102,'Anjali',26,45000,2,'2022-03-15'),
(103,'Rahul',29,55000,1,'2021-06-20'),
(104,'Akhil',25,30000,3,'2023-07-12'),
(105,'Priya',28,60000,4,'2020-02-18'),
(106,'John',30,70000,1,'2019-05-22'),
(107,'Amal',23,28000,5,'2024-01-05'),
(108,'Sneha',27,48000,2,'2022-09-14'),
(109,'Ravi',32,75000,3,'2018-11-30'),
(110,'Anu',24,32000,4,'2023-04-25'),
(111,'Kiran',29,52000,1,'2021-08-19'),
(112,'Meera',31,65000,2,'2020-12-11'),
(113,'Asha',26,38000,5,'2022-05-16'),
(114,'David',35,85000,3,'2017-10-09'),
(115,'Nikhil',27,42000,1,'2022-02-21'),
(116,'Anand',28,58000,4,'2021-03-17'),
(117,'Divya',25,36000,2,'2023-08-08'),
(118,'Vishnu',30,62000,5,'2020-06-13'),
(119,'Amit',33,90000,1,'2018-04-04'),
(120,'Lakshmi',29,50000,3,'2021-11-27'),
(121,'Suresh',34,72000,4,'2019-09-15'),
(122,'Aarav',23,29000,1,'2024-02-10'),
(123,'Neha',26,41000,2,'2022-07-19'),
(124,'Manu',31,68000,5,'2019-12-20'),
(125,'Ajay',27,46000,3,'2022-10-05'),
(126,'Reshma',28,54000,4,'2021-01-29'),
(127,'Arjun',25,33000,1,'2023-05-11'),
(128,'Swathi',32,78000,2,'2018-08-23'),
(129,'Vivek',29,59000,5,'2020-04-16'),
(130,'Albin',24,31000,3,'2023-09-07');

-- Verify the seed data.
SELECT COUNT(*) AS employee_count FROM employees;
SELECT COUNT(*) AS department_count FROM departments;
