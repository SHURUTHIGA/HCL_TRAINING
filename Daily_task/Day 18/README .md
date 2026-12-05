
## 1. Aim

To normalise the given flat `college_registrations` spreadsheet into Third Normal Form (3NF) and draw the corresponding Entity Relationship (ER) diagram.

## 2. Given Data – Unnormalised Form (UNF)

Consider the following college registration table:

| Student_ID | Student_Name | Course_ID | Course_Name | Faculty_ID | Faculty_Name | Fee |
|------------|--------------|-----------|-------------|------------|--------------|-----|
| S101 | Arun | C01 | Java | F01 | Ravi | 5000 |
| S101 | Arun | C02 | Python | F02 | Meena | 4000 |
| S102 | Priya | C01 | Java | F01 | Ravi | 5000 |
| S103 | Rahul | C03 | DBMS | F03 | Anu | 4500 |
| S102 | Priya | C02 | Python | F02 | Meena | 4000 |

### Problems in the UNF table

1. Repetition of student information.
2. Repetition of course and faculty information.
3. Update anomaly.
4. Insertion anomaly.
5. Deletion anomaly.

## 3. First Normal Form (1NF)

**Definition:** A table is in 1NF if all attributes contain atomic values and there are no repeating groups.

### Conversion

- Ensure every cell contains a single value.
- Remove multivalued attributes.
- Identify the primary key.

**Primary Key:** `(Student_ID, Course_ID)`

The given table satisfies 1NF because all values are atomic.

**Result:** The table is converted into First Normal Form.

## 4. Second Normal Form (2NF)

**Definition:** A table is in 2NF if it is in 1NF and contains no partial dependencies.

### Functional Dependencies

- Student_ID → Student_Name
- Course_ID → Course_Name
- Course_ID → Faculty_ID
- Course_ID → Faculty_Name
- Course_ID → Fee

### Decomposition

**Table 1: STUDENTS**

| Student_ID (PK) | Student_Name |
|-----------------|--------------|
| S101 | Arun |
| S102 | Priya |
| S103 | Rahul |

**Table 2: COURSES**

| Course_ID (PK) | Course_Name | Faculty_ID | Faculty_Name | Fee |
|----------------|-------------|------------|--------------|-----|
| C01 | Java | F01 | Ravi | 5000 |
| C02 | Python | F02 | Meena | 4000 |
| C03 | DBMS | F03 | Anu | 4500 |

**Table 3: REGISTRATIONS**

| Student_ID (PK, FK) | Course_ID (PK, FK) |
|---------------------|--------------------|
| S101 | C01 |
| S101 | C02 |
| S102 | C01 |
| S103 | C03 |
| S102 | C02 |

**Result:** Partial dependencies are removed. The database is now in 2NF.

## 5. Third Normal Form (3NF)

**Definition:** A table is in 3NF if it is in 2NF and contains no transitive dependencies.

### Identify Transitive Dependency

Course_ID → Faculty_ID

Faculty_ID → Faculty_Name

Therefore:

Course_ID → Faculty_Name

Faculty_Name depends on Faculty_ID rather than directly on the primary key.

### Final Decomposition into 3NF

**Table 1: STUDENTS**

| Student_ID (PK) | Student_Name |
|-----------------|--------------|
| S101 | Arun |
| S102 | Priya |
| S103 | Rahul |

**Table 2: FACULTY**

| Faculty_ID (PK) | Faculty_Name |
|-----------------|--------------|
| F01 | Ravi |
| F02 | Meena |
| F03 | Anu |

**Table 3: COURSES**

| Course_ID (PK) | Course_Name | Faculty_ID (FK) | Fee |
|----------------|-------------|-----------------|-----|
| C01 | Java | F01 | 5000 |
| C02 | Python | F02 | 4000 |
| C03 | DBMS | F03 | 4500 |

**Table 4: REGISTRATIONS**

| Student_ID (PK, FK) | Course_ID (PK, FK) |
|---------------------|--------------------|
| S101 | C01 |
| S101 | C02 |
| S102 | C01 |
| S103 | C03 |
| S102 | C02 |

**Result:** Transitive dependencies are removed. The database is now in Third Normal Form.

## 6. Final ER Diagram

Draw the following entities and relationships:

```text
STUDENTS (1) ───── (M) REGISTRATIONS

COURSES (1) ───── (M) REGISTRATIONS

FACULTY (1) ───── (M) COURSES
```

### Entity Attributes

**STUDENTS**
- Student_ID (Primary Key)
- Student_Name

**REGISTRATIONS**
- Student_ID (Primary Key, Foreign Key)
- Course_ID (Primary Key, Foreign Key)

**COURSES**
- Course_ID (Primary Key)
- Course_Name
- Faculty_ID (Foreign Key)
- Fee

**FACULTY**
- Faculty_ID (Primary Key)
- Faculty_Name

## 7. Result

The `college_registrations` table was successfully normalised from UNF to 1NF, 2NF and 3NF.

The final database consists of four tables:

1. Students
2. Courses
3. Faculty
4. Registrations

Normalisation reduces data redundancy, eliminates anomalies and improves database consistency.
