# Student Management System – Java + SQLite

A small console-based CRUD project suitable for Java fresher students.

## Technology
- Java SE 17
- Eclipse IDE
- SQLite
- JDBC
- SQLite JDBC

## Features
1. Add a student
2. View all students
3. Search by student ID
4. Update student details
5. Delete a student
6. Exit

## Project structure

```text
StudentManagementSystem_Java_MySQL/
├── src/
│   └── com/training/sms/
│       ├── DBConnection.java
│       ├── Student.java
│       ├── StudentDAO.java
│       └── Main.java
├── database/
│   └── student_management.sql
└── README_STUDENT_AND_TRAINER.md
```

## Setup
The app uses an embedded `student_management.db` SQLite database. No MySQL installation or password is required.

The database and three sample records are created automatically on first run.

## Setup in Eclipse
1. Open Eclipse.
2. Select **File → New → Java Project**.
3. Name the project `StudentManagementSystem`.
4. Use JavaSE-17 (or a compatible installed JDK).
5. Under `src`, create package `com.training.sms`.
6. Copy the four `.java` files into that package.
7. Download/install MySQL Connector/J if it is not already available.
8. Right-click the project → **Build Path → Configure Build Path → Libraries → Add External JARs**.
9. Select the MySQL Connector/J JAR file and apply the changes.
10. Open `DBConnection.java` and update `USER` and `PASSWORD` for your local MySQL account.
11. Run `Main.java` as **Java Application**.

## Important configuration
The default JDBC URL is:

`jdbc:mysql://localhost:3306/student_management`

Change the URL if your MySQL server uses a different host, port, or database name. Replace `your_mysql_password` with the password configured on your machine. Do not share a real database password with students or commit it to source control.

## Concepts demonstrated
- Classes and objects
- Encapsulation
- Constructors and getters
- ArrayList and List
- Loops, switch and methods
- Exception handling
- JDBC Connection, PreparedStatement and ResultSet
- SQL INSERT, SELECT, UPDATE and DELETE
- try-with-resources
- DAO pattern and separation of concerns

## Student assignment extensions
1. Add a phone number column and field.
2. Add a menu option to search by email.
3. Add a menu option to display students enrolled in a selected course.
4. Add validation for email format.
5. Add a confirmation before updating a record.
6. Add sorting by student name or fees.
7. Add a report showing total students and total fees.
8. Add a course table and use a foreign key.
9. Add a fee-payment table and payment history.
10. Build a simple Swing or JavaFX user interface as an advanced extension.

## Suggested classroom sequence
- Step 1: Run the SQL script and inspect the table.
- Step 2: Test DBConnection.
- Step 3: Explain Student model class.
- Step 4: Demonstrate add and view.
- Step 5: Demonstrate search, update and delete.
- Step 6: Ask students to implement one extension independently.

## Troubleshooting
- **No suitable driver:** check that MySQL Connector/J is added to the Eclipse Build Path.
- **Access denied:** check MySQL username, password and privileges.
- **Unknown database:** execute the SQL setup script and check the JDBC URL.
- **Communications link failure:** make sure the MySQL server is running and the port is correct.
- **Duplicate email:** each student email must be unique because the database column has a UNIQUE constraint.
