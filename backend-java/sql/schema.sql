-- ====================================================================
-- FOOD DELIVERY APPLICATION - DATABASE SCHEMA DDL
-- Target Engine: MySQL 5.7 / 8.0+
-- Database: food_app_db
-- ====================================================================

CREATE DATABASE IF NOT EXISTS food_app_db;
USE food_app_db;

-- Drop table if already exists
DROP TABLE IF EXISTS menu_items;

-- Create Menu Items catalog table
CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    rating DECIMAL(3, 1) DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
