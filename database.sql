CREATE DATABASE IF NOT EXISTS employee_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE employee_db;

CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    position VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL
);

INSERT INTO employees(name, position, salary) VALUES
('Ivan Petrenko', 'Manager', 25000),
('Olena Kovalenko', 'Accountant', 22000),
('Andrii Shevchenko', 'Developer', 35000);
