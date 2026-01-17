-- Script SQL para rellenar la base de datos del proyecto servidor (e-commerce/gym)
-- Ejecutar en orden: Categories -> Products -> Users -> CartItems
-- Asumiendo MySQL/MariaDB con InnoDB

-- 1. Insertar CATEGORÍAS (ej: productos de gym)
INSERT INTO category (name, description) VALUES
                                             ('Ropa Deportiva', 'Camisetas, pantalones y accesorios para entrenamiento'),
                                             ('Suplementos', 'Proteínas, creatina y vitaminas para fitness'),
                                             ('Equipamiento', 'Pesas, máquinas y herramientas de gym'),
                                             ('Accesorios', 'Botellas, guantes y toallas');

-- 2. Insertar PRODUCTOS (Muscle Fit Gym theme)
INSERT INTO product (name, description, image_url, sku, price, cuantity, category_id) VALUES
-- Ropa
('Camiseta Muscle Fit Pro', 'Camiseta transpirable de algodón orgánico', '/images/camiseta-pro.jpg', 'MF-C001', 29.99, 50.00, 1),
('Pantalones Gym Elite', 'Pantalones compresión alta rendimiento', '/images/pantalones-elite.jpg', 'MF-P001', 45.50, 30.00, 1),
('Sudadera Pre-Entreno', 'Sudadera ligera con capucha', '/images/sudadera.jpg', 'MF-S001', 39.99, 20.00, 1),

-- Suplementos
('Proteína Whey Gold', 'Proteína aislada 24g por dosis', '/images/whey-gold.jpg', 'MF-W001', 59.99, 100.00, 2),
('Creatina Monohidratada', 'Creatina pura 5g por serving', '/images/creatina.jpg', 'MF-CR001', 24.99, 75.00, 2),
('BCAA Recovery', 'Aminoácidos ramificados 2:1:1', '/images/bcaa.jpg', 'MF-B001', 34.50, 60.00, 2),

-- Equipamiento
('Mancuernas 10kg', 'Mancuernas ajustables ergonómicas', '/images/mancuernas.jpg', 'MF-M001', 89.99, 15.00, 3),
('Colchoneta Yoga Pro', 'Colchoneta antideslizante extra grueso', '/images/colchoneta.jpg', 'MF-Y001', 29.99, 40.00, 3),

-- Accesorios
('Botella Termo 1L', 'Botella acero inoxidable aislada', '/images/botella.jpg', 'MF-BT001', 19.99, 80.00, 4),
('Guantes Entrenamiento', 'Guantes acolchados antiampollas', '/images/guantes.jpg', 'MF-G001', 22.50, 50.00, 4);

-- 3. Insertar USUARIOS (clientes gym)
INSERT INTO user (email, username, confirm_password, birth_date) VALUES
                                                                   ('manuel@example.com', 'manucastillo', 'password123', '1996-10-15'),
                                                                   ('cliente1@musclefit.com', 'gymlover29', 'fitpass2026', '1997-03-22'),
                                                                   ('admin@proyecto.com', 'adminvdm', 'admin2026', '1985-07-10');

-- 4. Insertar ITEMS DE CARRITO (relacionando users y products)
INSERT INTO cart_item (quantity, create_date, modified_date, user_id, product_id) VALUES
-- Carrito de Manuel (productos ropa + suplemento)
(2.000, '2026-01-17 10:30:00', '2026-01-17 10:30:00', 1, 1),  -- 2 camisetas
(1.000, '2026-01-17 11:00:00', '2026-01-17 15:20:00', 1, 4),  -- 1 whey
(1.500, '2026-01-17 12:15:00', '2026-01-17 12:15:00', 1, 8),  -- 1.5 botellas

-- Carrito cliente1 (suplementos + equipamiento)
(3.000, '2026-01-16 09:45:00', '2026-01-17 14:00:00', 2, 5),  -- 3 creatinas
(1.000, '2026-01-16 14:20:00', '2026-01-16 14:20:00', 2, 7),  -- 1 colchoneta

-- Carrito admin (accesorios)
(5.000, '2026-01-17 09:00:00', '2026-01-17 16:00:00', 3, 9);  -- 5 botellas

-- Verificación (opcional)
-- SELECT 'Users: ', COUNT(*) FROM user;
-- SELECT 'Products: ', COUNT(*) FROM product;
-- SELECT 'Categories: ', COUNT(*) FROM category;
-- SELECT 'CartItems: ', COUNT(*) FROM cart_item;
