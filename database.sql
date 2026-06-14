-- ================================================
-- ValleTech - Script de Base de Datos
-- Ejecutar en MySQL antes de correr la aplicación
-- ================================================

CREATE DATABASE IF NOT EXISTS valletech_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE valletech_db;

-- Tabla de usuarios para login
CREATE TABLE IF NOT EXISTS usuarios (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    usuario  VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Tabla de productos
CREATE TABLE IF NOT EXISTS productos (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    nombre    VARCHAR(100)   NOT NULL,
    categoria VARCHAR(50)    NOT NULL,
    precio    DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    stock     INT            NOT NULL DEFAULT 0
);

-- Usuario de prueba: admin / 1234
INSERT INTO usuarios (usuario, password)
VALUES ('admin', '1234')
ON DUPLICATE KEY UPDATE password = '1234';

-- Datos de ejemplo
INSERT INTO productos (nombre, categoria, precio, stock) VALUES
('Laptop HP 15'        , 'Electrónica'  , 2500.00,  8),
('Mouse Inalámbrico'   , 'Periféricos'  ,   45.00, 50),
('Teclado Mecánico'    , 'Periféricos'  ,  120.00, 30),
('Monitor 24"'         , 'Electrónica'  ,  750.00, 12),
('Audífonos Bluetooth' , 'Audio'        ,   85.00, 25),
('Silla Ergonómica'    , 'Mobiliario'   ,  380.00,  6);
