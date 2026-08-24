CREATE DATABASE library_management;

USE library_management;

CREATE TABLE books (
    book_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(150) NOT NULL,
    category VARCHAR(100),
    quantity INT NOT NULL DEFAULT 1,
    available_quantity INT NOT NULL DEFAULT 1
);

CREATE TABLE members (
    member_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    email VARCHAR(100)
);

CREATE TABLE book_issues (
    issue_id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    issue_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    fine DECIMAL(10,2) DEFAULT 0,
    status VARCHAR(20) DEFAULT 'ISSUED',

    FOREIGN KEY (book_id) REFERENCES books(book_id),
    FOREIGN KEY (member_id) REFERENCES members(member_id)
);

INSERT INTO books
(title, author, category, quantity, available_quantity)
VALUES
('Java Programming', 'Herbert Schildt', 'Programming', 5, 5),
('Database System Concepts', 'Abraham Silberschatz', 'Database', 3, 3),
('Clean Code', 'Robert C. Martin', 'Programming', 4, 4),
('Computer Networks', 'Andrew S. Tanenbaum', 'Networking', 2, 2);

INSERT INTO members
(name, phone, email)
VALUES
('Arun Kumar', '9876543210', 'arun@gmail.com'),
('Priya Devi', '9876543211', 'priya@gmail.com');
