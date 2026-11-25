CREATE DATABASE school_db;
USE school_db;
CREATE  TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    age INT CHECK (age > 5),
    city VARCHAR(20) DEFAULT "Delhi",
    admission_date DATE
);
INSERT INTO students (student_id, student_name, email, age, city, admission_date)
VALUES
(1, 'Rahul Sharma', 'rahul@gmail.com', 21, 'Delhi', '2025-07-10'),
(2, 'Priya Singh', 'priya@gmail.com', 22, 'Noida', '2025-07-12'),
(3, 'Aman Verma', 'aman@gmail.com', 20, 'Ghaziabad', '2025-07-15'),
(4, 'Sneha Gupta', 'sneha@gmail.com', 21, 'Lucknow', '2025-07-18'),
(5, 'Arjun Kumar', 'arjun@gmail.com', 23, 'Mumbai', '2025-07-20'),
(6, 'Neha Sharma', 'neha@gmail.com', 22, 'Jaipur', '2025-07-22'),
(7, 'Karan Mehta', 'karan@gmail.com', 20, 'Pune', '2025-07-25'),
(8, 'Anjali Verma', 'anjali@gmail.com', 21, 'Agra', '2025-07-28'),
(9, 'Rohit Yadav', 'rohit@gmail.com', 22, 'Kanpur', '2025-07-30'),
(10, 'Simran Kaur', 'simran@gmail.com', 20, 'Chandigarh', '2025-08-01');
SHOW CREATE TABLE students;
SELECT * FROM students;

CREATE TABLE marks (
    mark_id INT PRIMARY KEY AUTO_INCREMENT, 
    student_id INT,
    subject VARCHAR(30),
    score INT, 
    FOREIGN KEY(student_id) REFERENCES students (student_id)
);

INSERT INTO students (student_id, student_name, email, age, city, admission_date)
VALUES (11, 'Vikash Kumar', 'vikash@gmail.com', 22, 'Noida', '2025-08-05');

INSERT INTO students
(student_id, student_name, email, age, city, admission_date)
VALUES
(12, 'Aditya Singh', 'aditya@gmail.com', 21, 'Delhi', '2025-08-10'),
(13, 'Pooja Sharma', 'pooja@gmail.com', 22, 'Noida', '2025-08-12'),
(14, 'Mohit Verma', 'mohit@gmail.com', 20, 'Agra', '2025-08-15'),
(15, 'Kavya Gupta', 'kavya@gmail.com', 23, 'Jaipur', '2025-08-18'),
(16, 'Sahil Kumar', 'sahil@gmail.com', 21, 'Pune', '2025-08-20');
INSERT INTO marks (student_id, subject, score)
VALUES
(1, 'Maths', 85),
(1, 'Science', 90),
(1, 'English', 78),
(2, 'Maths', 72),
(2, 'Science', 80),
(2, 'English', 88),
(3, 'Maths', 95),
(3, 'Science', 92),
(3, 'English', 85),
(4, 'Maths', 68);

INSERT INTO students
(student_id, student_name, email, age, city, admission_date)
VALUES
(17, 'Amit Sharma', 'rahul@gmail.com', 22, 'Delhi', '2025-08-25');

UPDATE marks 
SET score = score + 5
WHERE subject = 'Maths';

SELECT * FROM marks;

UPDATE students 
SET city = 'Noida'
WHERE student_id = 2;
 SELECT* FROM students;

UPDATE students
SET age = age +1
WHERE city = 'Delhi';

DELETE FROM students
WHERE student_id = 6;
