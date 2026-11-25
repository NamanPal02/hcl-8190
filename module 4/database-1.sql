CREATE DATABASE hcltraining_db;
USE hcltraining_db;
CREATE TABLE trainers(
    faculty_id INT PRIMARY KEY,
    faculty_name VARCHAR(50) NOT NULL,
    designation VARCHAR(20),
    mobile_no INT, 
    experience INT,
    Salary INT NOT NULL CHECK (Salary > 0)
);
DESCRIBE trainers;
SHOW CREATE TABLE trainers;
SELECT * FROM trainers;
ALTER TABLE trainers
ADD Age INT CHECK (age > 18);
CREATE TABLE department (
    dept_id INT PRIMARY KEY AUTO_INCREMENT ,
    dept_name VARCHAR(20),
    dept_location VARCHAR(20)
);
DESCRIBE department;
INSERT INTO department (dept_id, dept_name, dept_location)
VALUES
(1, 'CSE', 'KC'),
(2,'AIML', 'Aryabhatta'),
(3, 'DS', 'Raman');
DESCRIBE department;
TRUNCATE TABLE department;
DESCRIBE department;

