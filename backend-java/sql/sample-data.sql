-- ====================================================================
-- FOOD DELIVERY APPLICATION - SAMPLE DATA DML
-- Initial catalog seeding for menu_items table
-- ====================================================================

USE food_app_db;

INSERT INTO menu_items (item_id, name, category, price, is_available, rating) VALUES
(101, 'Margherita Pizza', 'Pizza', 299.00, TRUE, 4.5),
(102, 'Paneer Butter Masala', 'Main Course', 349.00, TRUE, 4.7),
(103, 'Chicken Biryani', 'Biryani', 399.00, TRUE, 4.8),
(104, 'Garlic Bread', 'Sides', 149.00, FALSE, 4.2),
(105, 'Veg Supreme Burger', 'Burgers', 189.00, TRUE, 4.6),
(106, 'Chocolate Lava Cake', 'Desserts', 129.00, TRUE, 4.9);
