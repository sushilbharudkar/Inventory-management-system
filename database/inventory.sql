CREATE DATABASE IF NOT EXISTS inventory_db;

USE inventory_db;

CREATE TABLE IF NOT EXISTS products (
    id INT PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    price DOUBLE NOT NULL,
    quantity INT NOT NULL
);