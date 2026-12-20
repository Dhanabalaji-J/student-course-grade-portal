# Student Course & Grade Portal

A menu-driven console application built with **Java (JDBC)** and **MySQL** to manage students, courses, enrollments, grades, and weighted GPA calculations.

## Features
- View and add students
- View and add courses (with credit weights)
- Enroll students in courses (prevents duplicate enrollments via unique constraint)
- Assign or update grades and grade points
- View a student's full transcript and calculated weighted GPA

## Tech Stack
- **Language:** Java
- **Database:** MySQL
- **Connectivity:** JDBC (`mysql-connector-j`)

## Demo Screenshot
<img width="1917" height="1011" alt="Screenshot 2026-12-20 210855" src="https://github.com/user-attachments/assets/d22f03ec-c42d-4d9e-a853-6cda5e47e70a" />

## Project Structure
```text
Student-Course-Grade-Portal/
├── images/
│   └── demo.png
├── lib/                 # Place mysql-connector-j-26.10.0.jar here (gitignored)
├── src/
│   ├── DBConnection.java
│   └── Main.java
├── .gitignore
├── README.md
└── schema.sql


