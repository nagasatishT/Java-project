-- CREATE DATABASE IF NOT EXISTS registrations;
-- USE registrations;

-- CREATE TABLE IF NOT EXISTS students (
--     student_id INT AUTO_INCREMENT PRIMARY KEY,
--     name VARCHAR(100) NOT NULL,
--     email VARCHAR(100) UNIQUE NOT NULL
-- );

-- CREATE TABLE IF NOT EXISTS courses (
--     course_id INT AUTO_INCREMENT PRIMARY KEY,
--     course_name VARCHAR(100) NOT NULL,
--     credits INT NOT NULL
-- );

-- CREATE TABLE IF NOT EXISTS student_courses (
--     student_id INT,
--     course_id INT,
--     PRIMARY KEY(student_id, course_id),
--     FOREIGN KEY(student_id) REFERENCES students(student_id),
--     FOREIGN KEY(course_id) REFERENCES courses(course_id)
-- );

-- -- Insert some default courses
-- INSERT IGNORE INTO courses (course_id, course_name, credits) VALUES 
-- (1, 'Introduction to Java', 3),
-- (2, 'Advanced Java', 4),
-- (3, 'Database Management Systems', 3),
-- (4, 'Data Structures and Algorithms', 4),
-- (5, 'Web Development', 3);
