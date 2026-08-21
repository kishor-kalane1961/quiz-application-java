-- CREATE DATABASE quiz_app;
-- show databases;

use quiz_app;

-- CREATE TABLE users (
--      user_id INT AUTO_INCREMENT PRIMARY KEY,
--      name VARCHAR(50),
--      email VARCHAR(50) UNIQUE,
--      password VARCHAR(50),
--      role VARCHAR(10)  -- admin / user
-- );

-- INSERT INTO users(name,email,password,role) VALUES
-- ('Admin','admin@gmail.com','123','admin'),
-- ('User','user@gmail.com','123','user');

-- select *from users;

-- CREATE TABLE quiz (
--     quiz_id INT AUTO_INCREMENT PRIMARY KEY,
--     quiz_name VARCHAR(100),
--     created_by INT
-- );

-- CREATE TABLE questions (
--     question_id INT AUTO_INCREMENT PRIMARY KEY,
--     quiz_id INT,
--     question_text VARCHAR(255),
--     option_a VARCHAR(100),
--     option_b VARCHAR(100),
--     option_c VARCHAR(100),
--     option_d VARCHAR(100),
--     correct_option CHAR(1),
--     explanation VARCHAR(255)
-- );

-- CREATE TABLE quiz_requests (
--     request_id INT AUTO_INCREMENT PRIMARY KEY,
--     user_id INT,
--     quiz_id INT,
--     status VARCHAR(20)
-- );

-- CREATE TABLE quiz_attempt (
--     attempt_id INT AUTO_INCREMENT PRIMARY KEY,
--     user_id INT,
--     quiz_id INT,
--     score INT
-- );
-- select *from quiz_requests;
-- DELETE FROM quiz WHERE quiz_id = 2;
-- DELETE FROM quiz_requests WHERE request_id > 0;
-- DELETE FROM questions WHERE question_id > 0;
-- DELETE FROM quiz WHERE quiz_id > 0;

-- ALTER TABLE quiz_attempt
-- ADD COLUMN attempt_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- ALTER TABLE quiz ADD COLUMN time_limit INT;
-- SELECT * FROM quiz;
-- JOIN users u ON u.user_id = quiz_attempt.user_id;

-- SELECT user_id, MAX(score) AS best_score
-- FROM quiz_attempt
-- WHERE quiz_id = ?
-- GROUP BY user_id
-- ORDER BY best_score DESC;

-- SET FOREIGN_KEY_CHECKS = 0;

-- TRUNCATE TABLE quiz_attempt;
-- TRUNCATE TABLE quiz_requests;
-- TRUNCATE TABLE questions;
-- TRUNCATE TABLE quiz;
-- TRUNCATE TABLE users;

-- SET FOREIGN_KEY_CHECKS = 1;

SELECT * FROM quiz;
-- SELECT * FROM questions;
-- SELECT * FROM quiz_requests;
-- SELECT * FROM quiz_attempt;
 -- SELECT * FROM users;
