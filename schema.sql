CREATE DATABASE IF NOT EXISTS student_portal;
USE student_portal;

-- 1. Students table
CREATE TABLE students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(50) NOT NULL
);

-- 2. Courses table
CREATE TABLE courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_code VARCHAR(15) UNIQUE NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    credits INT NOT NULL CHECK (credits > 0)
);

-- 3. Enrollments table (Many-to-Many junction table with Grade)
CREATE TABLE enrollments (
    enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    grade VARCHAR(2) DEFAULT NULL, -- e.g., 'A', 'B+', 'C', or NULL if ongoing
    grade_points DECIMAL(3, 2) DEFAULT NULL, -- e.g., 4.00, 3.50 (or 10-point scale)
    UNIQUE (student_id, course_id), -- Prevents duplicate enrollment in the same course
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

-- Sample Data
INSERT INTO students (name, email, department) VALUES
('Aarav Sharma', 'aarav@uni.edu', 'CSE'),
('Priya Nair', 'priya@uni.edu', 'ECE');

INSERT INTO courses (course_code, course_name, credits) VALUES
('CSE2008', 'Operating Systems', 4),
('CSE1005', 'Database Management Systems', 4),
('MAT1002', 'Linear Algebra', 3);

INSERT INTO enrollments (student_id, course_id, grade, grade_points) VALUES
(1, 1, 'A', 9.00),
(1, 2, 'S', 10.00),
(2, 1, 'B', 8.00);