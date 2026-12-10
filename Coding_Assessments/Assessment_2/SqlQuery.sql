CREATE DATABASE CourseManagement;
USE CourseManagement;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    admission_date DATE NOT NULL
);

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,
    CHECK (course_fee > 0)
);

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    status VARCHAR(20),
    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id),
    CHECK (status IN ('Enrolled','Completed','Cancelled'))
);

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT,
    amount DECIMAL(10,2),
    payment_date DATE,
    payment_status VARCHAR(20),
    FOREIGN KEY (enrollment_id) REFERENCES Enrollment(enrollment_id),
    CHECK (payment_status IN ('Success','Pending','Failed'))
);

INSERT INTO Student VALUES
(101,'Arun','CSE','arun@gmail.com','2024-06-10'),
(102,'Bala','IT','bala@gmail.com','2024-06-12'),
(103,'Charan','ECE','charan@gmail.com','2024-06-15'),
(104,'Divya','CSE','divya@gmail.com','2024-06-18'),
(105,'Eswar','EEE','eswar@gmail.com','2024-06-20'),
(106,'Farhana','IT','farhana@gmail.com','2024-06-22'),
(107,'Ganesh','CSE','ganesh@gmail.com','2024-06-24'),
(108,'Harini','ECE','harini@gmail.com','2024-06-25'),
(109,'Ishwarya','CSE','ishu@gmail.com','2024-06-27'),
(110,'John','MECH','john@gmail.com','2024-06-30');

INSERT INTO Course VALUES
(201,'Java Programming','Programming',12000),
(202,'Python Programming','Programming',10000),
(203,'Web Development','Web',18000),
(204,'Data Science','Analytics',25000),
(205,'SQL Database','Database',8000);

INSERT INTO Enrollment VALUES
(301,101,201,'2024-07-01','Enrolled'),
(302,101,202,'2024-07-02','Completed'),
(303,102,203,'2024-07-03','Enrolled'),
(304,103,201,'2024-07-04','Completed'),
(305,104,205,'2024-07-05','Enrolled'),
(306,105,202,'2024-07-06','Cancelled'),
(307,106,203,'2024-07-07','Enrolled'),
(308,107,204,'2024-07-08','Completed'),
(309,107,205,'2024-07-09','Enrolled'),
(310,108,201,'2024-07-10','Enrolled'),
(311,109,202,'2024-07-11','Completed'),
(312,109,203,'2024-07-12','Enrolled'),
(313,110,205,'2024-07-13','Enrolled'),
(314,104,201,'2024-07-14','Completed'),
(315,106,205,'2024-07-15','Enrolled');

INSERT INTO Payment VALUES
(401,301,12000,'2024-07-01','Success'),
(402,302,10000,'2024-07-02','Success'),
(403,303,18000,'2024-07-03','Pending'),
(404,304,12000,'2024-07-04','Success'),
(405,305,8000,'2024-07-05','Pending'),
(406,306,10000,'2024-07-06','Failed'),
(407,307,18000,'2024-07-07','Success'),
(408,308,25000,'2024-07-08','Success'),
(409,309,8000,'2024-07-09','Pending'),
(410,310,12000,'2024-07-10','Success'),
(411,311,10000,'2024-07-11','Success'),
(412,312,18000,'2024-07-12','Pending'),
(413,313,8000,'2024-07-13','Success'),
(414,314,12000,'2024-07-14','Success'),
(415,315,8000,'2024-07-15','Pending');

SELECT *
FROM Student
WHERE department='CSE';

SELECT * FROM Course 
WHERE course_fee BETWEEN 5000 AND 20000;

SELECT
s.student_id,
s.student_name,
COUNT(e.course_id) AS total_courses
FROM Student s
INNER JOIN Enrollment e
ON s.student_id=e.student_id
GROUP BY s.student_id,s.student_name
HAVING COUNT(e.course_id)>1;

SELECT
s.student_name,
c.course_name
FROM Student s
LEFT JOIN Enrollment e
ON s.student_id=e.student_id
LEFT JOIN Course c
ON e.course_id=c.course_id;

SELECT
c.course_name,
COUNT(e.enrollment_id) AS total_enrollments
FROM Course c
LEFT JOIN Enrollment e
ON c.course_id=e.course_id
GROUP BY c.course_name;

SELECT
c.course_name,
COUNT(e.enrollment_id) AS total
FROM Course c
JOIN Enrollment e
ON c.course_id=e.course_id
GROUP BY c.course_name
HAVING COUNT(e.enrollment_id)>3;

SELECT
SUM(amount) AS Total_Revenue
FROM Payment
WHERE payment_status='Success';

CREATE VIEW Student_Course_View AS
SELECT
s.student_name,
c.course_name,
e.enrollment_date,
p.payment_status
FROM Student s
JOIN Enrollment e
ON s.student_id=e.student_id
JOIN Course c
ON e.course_id=c.course_id
JOIN Payment p
ON e.enrollment_id=p.enrollment_id;

SELECT * FROM Student_Course_View;

CREATE INDEX idx_student_enrollment
ON Enrollment(student_id);

START TRANSACTION;
INSERT INTO Student
VALUES
(111,'Keerthi','CSE','keerthi@gmail.com','2024-08-01');
COMMIT;

START TRANSACTION;
INSERT INTO Student
VALUES
(112,'Lokesh','IT','lokesh@gmail.com','2024-08-02');
ROLLBACK;


SELECT
s.student_name,
c.course_name,
p.payment_status
FROM Student s
JOIN Enrollment e
ON s.student_id=e.student_id
JOIN Course c
ON e.course_id=c.course_id
JOIN Payment p
ON e.enrollment_id=p.enrollment_id
WHERE p.payment_status<>'Success';
