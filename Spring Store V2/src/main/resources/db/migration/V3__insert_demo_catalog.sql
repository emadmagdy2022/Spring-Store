START TRANSACTION;

INSERT INTO categories (name) VALUES ('Electronics');

INSERT INTO products (name, price, description, category_id)
VALUES
    ('Wireless Mouse', 24.99, 'Compact wireless mouse with an adjustable scroll wheel.', LAST_INSERT_ID()),
    ('USB-C Hub', 39.99, 'Four-port hub for connecting USB accessories.', LAST_INSERT_ID());

INSERT INTO categories (name) VALUES ('Home & Kitchen');

INSERT INTO products (name, price, description, category_id)
VALUES
    ('Ceramic Mug', 12.50, 'Dishwasher-safe ceramic mug with a 350 mL capacity.', LAST_INSERT_ID()),
    ('Bamboo Cutting Board', 19.95, 'Bamboo cutting board with a juice groove.', LAST_INSERT_ID());

INSERT INTO categories (name) VALUES ('Stationery');

INSERT INTO products (name, price, description, category_id)
VALUES
    ('A5 Notebook', 8.99, 'A ruled notebook with 120 pages.', LAST_INSERT_ID()),
    ('Gel Pen Set', 6.50, 'Set of five fine-point black gel pens.', LAST_INSERT_ID());

COMMIT;
