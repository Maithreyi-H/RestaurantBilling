INSERT INTO menu_items (id, name, category, price) VALUES
(1, 'Margherita Pizza', 'Pizza', 8.99),
(2, 'Pepperoni Pizza', 'Pizza', 9.99),
(3, 'Caesar Salad', 'Salad', 6.99),
(4, 'Grilled Chicken', 'Main Course', 12.99),
(5, 'Spaghetti Carbonara', 'Pasta', 11.99),
(6, 'Chocolate Cake', 'Dessert', 4.99),
(7, 'Lemonade', 'Beverage', 2.99),
(8, 'Iced Tea', 'Beverage', 2.49);

INSERT INTO orders (order_id, item_id, quantity, total_price) VALUES
(1, 1, 2, 17.98),
(2, 3, 1, 6.99),
(3, 4, 1, 12.99),
(4, 2, 3, 29.97);

INSERT INTO bills (bill_id, total_amount, date) VALUES
(1, 54.94, '2023-10-01'),
(2, 29.99, '2023-10-02');