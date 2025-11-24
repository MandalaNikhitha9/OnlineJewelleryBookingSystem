-- Run this script in MySQL to create the database and tables.
CREATE DATABASE IF NOT EXISTS jewellerydb;
USE jewellerydb;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    price DOUBLE,
    imagePath VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    product_id INT,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);

INSERT INTO products (name, price, imagePath) VALUES
('Gold Ring', 15000, 'src/images/gold_ring.png'),
('Diamond Necklace', 45000, 'src/images/diamond_necklace.png'),
('Silver Bracelet', 8000, 'src/images/silver_bracelet.png'),
('Earrings Set', 12000, 'src/images/earrings.png');
