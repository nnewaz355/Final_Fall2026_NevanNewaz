CREATE DATABASE IF NOT EXISTS week14;
USE week14;

CREATE TABLE IF NOT EXISTS course_registration (
    registration_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL,
    student_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(20) NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    semester VARCHAR(20) NOT NULL,
    registration_date DATE NOT NULL
);