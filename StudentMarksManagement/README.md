# Student Marks Management System

A beginner-friendly Java and MySQL console-based application to manage student academic records.

## Features

- Add new student details
- View all student records
- Search students by ID
- Update student marks
- Delete student records
- Automatically calculate total marks, average and grade

## Technologies Used

- Java
- MySQL
- JDBC (Java Database Connectivity)
- VS Code

## Database Structure

Database: `student_db`

Table: `students`

Columns:

- id
- name
- department
- mark1
- mark2
- mark3
- total
- average
- grade

## Grade Calculation

- 90 and above – A
- 75 to 89 – B
- 60 to 74 – C
- 50 to 59 – D
- Below 50 – F

## How to Run

1. Install Java JDK.
2. Install MySQL Server.
3. Create the `student_db` database and `students` table.
4. Add MySQL Connector/J JAR inside the `lib` folder.
5. Configure your MySQL username and password in `DBConnection.java`.
6. Open the project folder in the terminal.
7. Compile:

```bash
javac -cp "lib/*" -d out src/*.java
```

8. Run:

```bash
java -cp "out;lib/*" Main
```

## Author

Yogapriya G
