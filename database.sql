CREATE DATABASE IF NOT EXISTS product_management;
USE product_management;

CREATE TABLE IF NOT EXISTS Products (
    ProductID INT PRIMARY KEY AUTO_INCREMENT,
    ProductName VARCHAR(100) NOT NULL,
    Category VARCHAR(50) NOT NULL,
    Price DECIMAL(10,2) NOT NULL,
    Quantity INT NOT NULL
);

-- Optional sample records for testing:
INSERT INTO Products (ProductName, Category, Price, Quantity) VALUES
('Wireless Mouse', 'Electronics', 599.00, 25),
('USB Keyboard', 'Electronics', 899.00, 12),
('Notebook', 'Stationery', 60.00, 3),
('Water Bottle', 'Accessories', 249.00, 40);
