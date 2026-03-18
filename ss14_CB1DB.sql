CREATE DATABASE ss14_cb1;
USE ss14_cb1;

CREATE TABLE students (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          name VARCHAR(100),
                          age INT
);

-- Viết stored procedure add_students để thêm sinh viên.

DELIMITER $$
CREATE PROCEDURE add_students(
    IN
    in_name VARCHAR(100),
    in_age INT
)
BEGIN
    INSERT INTO students
        SET
            name = in_name,
            age = in_age;
end $$
DELIMITER ;


