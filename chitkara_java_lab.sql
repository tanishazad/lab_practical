-- Step 1: Create and select the database
CREATE DATABASE chitkara_java_lab;
USE chitkara_java_lab;

-- Step 2: Create the Student table
CREATE TABLE  Student (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(50),
    marks DOUBLE
);

-- Step 3: Insert sample records
INSERT INTO Student (id, name, course, marks) VALUES
    (101, 'Tanish', 'CSE', 92.5),
    (102, 'Aarav', 'ECE', 85.0)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    course = VALUES(course),
    marks = VALUES(marks);

-- Step 4: Verify the table and records
SELECT * FROM Student;