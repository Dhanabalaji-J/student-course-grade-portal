# Student Course & Grade Portal

A menu-driven Java console application for managing students, courses, enrolments and grades. It uses JDBC to connect to MySQL and calculates a student's credit-weighted GPA from recorded course grade points.

<p align="center">
  <img width="900" src="https://github.com/user-attachments/assets/d22f03ec-c42d-4d9e-a853-6cda5e47e70a" alt="Student Course and Grade Portal console demo" />
</p>

## Features

- View and add student records.
- View and add courses with credit values.
- Enrol students in courses.
- Prevent duplicate enrolments through a database uniqueness constraint.
- Assign or update course grades and grade points.
- View a student's transcript.
- Calculate credit-weighted GPA from course credits and grade points.

## Technology

- Java
- MySQL
- JDBC
- MySQL Connector/J

## Database design

The schema creates a `student_portal` database with three related tables:

- `students` — student identity and department.
- `courses` — course code, name and credit value.
- `enrollments` — student/course relationship, grade and grade points.

Foreign keys maintain referential integrity. A unique constraint on `(student_id, course_id)` prevents the same student from being enrolled in the same course twice.

## Prerequisites

- JDK 17 or a compatible newer JDK.
- MySQL Server.
- MySQL Connector/J JAR.

## Setup

### 1. Create the database

Run the supplied SQL script in MySQL Workbench or the MySQL command line:

```sql
SOURCE schema.sql;
```

The script creates the database, tables and sample records.

### 2. Configure the database connection

The connection settings are in `src/DBConnection.java`. The current configuration connects to:

- URL: `jdbc:mysql://localhost:3306/student_portal`
- User: `root`
- Password: read from the `DB_PASSWORD` environment variable.

Set `DB_PASSWORD` in your terminal or IDE run configuration. Do not hard-code or commit a real database password.

### 3. Add MySQL Connector/J

Place the MySQL Connector/J JAR in the project `lib/` directory. The JAR is not committed to this repository.

### 4. Compile and run

From the project root, using the connector JAR in `lib`:

**Windows PowerShell:**

```powershell
javac -cp ".;lib/mysql-connector-j-<version>.jar" -d out src/DBConnection.java src/Main.java
java -cp "out;lib/mysql-connector-j-<version>.jar" Main
```

**macOS / Linux:**

```bash
javac -cp ".:lib/mysql-connector-j-<version>.jar" -d out src/DBConnection.java src/Main.java
java -cp "out:lib/mysql-connector-j-<version>.jar" Main
```

Replace `<version>` with the version of the Connector/J JAR you downloaded.

## Project structure

```text
student-course-grade-portal/
├── src/
│   ├── DBConnection.java
│   └── Main.java
├── schema.sql
├── lib/              # Add the Connector/J JAR locally
└── README.md
```

## Author

Dhanabalaji J
