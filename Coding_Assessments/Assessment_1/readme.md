Question 1 – Java Application Development (50 Marks)  

Title: Student Performance Analytics and Management System  
Develop a Java application to manage student academic records and generate performance analytics using Modern Java features (Java 8–21).  

Problem Description:  
A college wants to develop a Student Performance Analytics System to maintain student details, subject marks, and academic performance. The application should process student records using Java functional programming and the Streams API.
Requirements:  
1. Create a Student class with the following attributes:  
Student ID  
Student Name  
Department  
Semester  
Marks in three subjects

2. Implement the following functionalities:  
   1. Add a minimum of 10 student records.  
   2. Display all student details.  
   3. Filter students who scored more than 75% using Predicate and Streams.  
   4. Calculate the average marks using mapToDouble() and average().  
   5. Identify the student with the highest total marks.
   6. Group students based on their departments using Collectors.groupingBy().
   7. Sort students based on total marks using Comparator.
   8. Use Optional to handle cases where a student record is unavailable.
   9. Generate a department-wise student performance report.
       
3. Use lambda expressions and method references wherever appropriate.  
4. Use immutable collections wherever suitable.  
5. Implement at least one asynchronous operation using CompletableFuture to generate the performance report.  

Expected Output: Student records, filtered results, department-wise statistics, toppers list, and performance report.
