CREATE TABLE icecream_product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,          -- Candy Stick, Cup, Cone, Plate, Family Pack
    serve_type VARCHAR(50) NOT NULL,        -- Stick, Cup, Cone, Plate, Box
    flavour VARCHAR(50) NOT NULL,
    price DECIMAL(6,2) NOT NULL,
    image_url VARCHAR(255),                 -- Image path / CDN URL
    rating DECIMAL(2,1) DEFAULT 0.0,        -- 0.0 to 5.0
    rating_count INT DEFAULT 0,
    is_available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


INSERT INTO icecream_product
(name, category, serve_type, flavour, price, image_url, rating, rating_count) VALUES

-- 🍭 Candy Stick
('Choco Bar', 'Candy Stick', 'Stick', 'Chocolate', 30.00, '/images/choco_bar.jpg', 4.5, 120),
('Mango Dolly', 'Candy Stick', 'Stick', 'Mango', 25.00, '/images/mango_dolly.jpg', 4.2, 90),
('Orange Pop', 'Candy Stick', 'Stick', 'Orange', 20.00, '/images/orange_pop.jpg', 4.0, 70),
('Strawberry Stick', 'Candy Stick', 'Stick', 'Strawberry', 28.00, '/images/strawberry_stick.jpg', 4.3, 85),
('Vanilla Crunch', 'Candy Stick', 'Stick', 'Vanilla', 22.00, '/images/vanilla_crunch.jpg', 4.1, 65),

-- 🍨 Cup
('Vanilla Cup', 'Cup', 'Cup', 'Vanilla', 40.00, '/images/vanilla_cup.jpg', 4.4, 150),
('Chocolate Cup', 'Cup', 'Cup', 'Chocolate', 45.00, '/images/chocolate_cup.jpg', 4.6, 200),
('Strawberry Cup', 'Cup', 'Cup', 'Strawberry', 42.00, '/images/strawberry_cup.jpg', 4.3, 110),
('Mango Cup', 'Cup', 'Cup', 'Mango', 38.00, '/images/mango_cup.jpg', 4.2, 95),
('Pista Cup', 'Cup', 'Cup', 'Pista', 50.00, '/images/pista_cup.jpg', 4.7, 180),

-- 🍦 Cone
('Chocolate Cone', 'Cone', 'Cone', 'Chocolate', 55.00, '/images/choco_cone.jpg', 4.8, 240),
('Vanilla Cone', 'Cone', 'Cone', 'Vanilla', 50.00, '/images/vanilla_cone.jpg', 4.5, 210),
('Strawberry Cone', 'Cone', 'Cone', 'Strawberry', 52.00, '/images/strawberry_cone.jpg', 4.4, 175),
('Butterscotch Cone', 'Cone', 'Cone', 'Butterscotch', 60.00, '/images/butterscotch_cone.jpg', 4.6, 190),
('Double Choco Cone', 'Cone', 'Cone', 'Dark Chocolate', 65.00, '/images/double_choco_cone.jpg', 4.9, 320),

-- 🍽️ Plate Serve
('Chocolate Brownie Delight', 'Plate', 'Plate', 'Chocolate', 120.00, '/images/brownie_delight.jpg', 4.9, 410),
('Vanilla Hot Fudge', 'Plate', 'Plate', 'Vanilla', 110.00, '/images/hot_fudge.jpg', 4.7, 360),
('Strawberry Sundae', 'Plate', 'Plate', 'Strawberry', 115.00, '/images/strawberry_sundae.jpg', 4.6, 280),
('Triple Scoop Special', 'Plate', 'Plate', 'Mixed', 150.00, '/images/triple_scoop.jpg', 4.8, 390),
('Dry Fruit Fantasy', 'Plate', 'Plate', 'Dry Fruits', 160.00, '/images/dry_fruit_fantasy.jpg', 4.9, 250),

-- 👨‍👩‍👧‍👦 Family Pack
('Family Vanilla Pack', 'Family Pack', 'Box', 'Vanilla', 220.00, '/images/family_vanilla.jpg', 4.5, 140),
('Family Chocolate Pack', 'Family Pack', 'Box', 'Chocolate', 240.00, '/images/family_chocolate.jpg', 4.6, 165),
('Family Mango Pack', 'Family Pack', 'Box', 'Mango', 210.00, '/images/family_mango.jpg', 4.4, 130),

-- 🌈 Special / Traditional
('Rainbow Icecream', 'Special', 'Cup', 'Mixed Fruit', 70.00, '/images/rainbow.jpg', 4.3, 95),
('Blueberry Bliss', 'Special', 'Cup', 'Blueberry', 75.00, '/images/blueberry_bliss.jpg', 4.6, 115),
('Kulfi Malai', 'Traditional', 'Stick', 'Malai', 35.00, '/images/kulfi_malai.jpg', 4.7, 220),
('Kesar Pista Kulfi', 'Traditional', 'Stick', 'Kesar Pista', 45.00, '/images/kesar_pista_kulfi.jpg', 4.8, 260);


INSERT INTO icecream_product
(name, flavour, category, price, rating, image_url, serve_type)
VALUES
('Vanilla Stick', 'Vanilla', 'Stick', 50, 4.5, 'https://via.placeholder.com/150', 'Stick'),
('Chocolate Stick', 'Chocolate', 'Stick', 55, 4.2, 'https://via.placeholder.com/150', 'Stick'),
('Strawberry Stick', 'Strawberry', 'Stick', 60, 4.0, 'https://via.placeholder.com/150', 'Stick'),
('Mango Stick', 'Mango', 'Stick', 65, 4.1, 'https://via.placeholder.com/150', 'Stick'),
('Vanilla Plate', 'Vanilla', 'Plate', 70, 4.3, 'https://via.placeholder.com/150', 'Plate'),
('Chocolate Plate', 'Chocolate', 'Plate', 75, 4.4, 'https://via.placeholder.com/150', 'Plate'),
('Strawberry Plate', 'Strawberry', 'Plate', 80, 4.2, 'https://via.placeholder.com/150', 'Plate'),
('Mango Plate', 'Mango', 'Plate', 85, 4.0, 'https://via.placeholder.com/150', 'Plate'),
('Butterscotch Stick', 'Butterscotch', 'Stick', 55, 4.1, 'https://via.placeholder.com/150', 'Stick'),
('Oreo Stick', 'Oreo', 'Stick', 60, 4.5, 'https://via.placeholder.com/150', 'Stick');
-- add more rows similarly
