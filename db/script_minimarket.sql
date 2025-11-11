-- 1. Base de Datos
CREATE DATABASE IF NOT EXISTS minimarket_db;
USE minimarket_db;

-- 2. Tabla de Usuarios
CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    rol VARCHAR(20) NOT NULL
);

-- 3. Tabla de Categorías
CREATE TABLE categorias (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL
);

-- 4. Tabla de Productos (Inventario)
CREATE TABLE productos (
    id_producto INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL,
    id_categoria INT,
    FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria)
);

-- 5. Tabla de Ventas
CREATE TABLE ventas (
    id_venta INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    total DOUBLE NOT NULL,
    id_usuario INT,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario)
);

-- 6. Tabla de Detalle de Ventas
CREATE TABLE detalle_ventas (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_venta INT NOT NULL,
    id_producto INT NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DOUBLE NOT NULL,
    FOREIGN KEY (id_venta) REFERENCES ventas(id_venta),
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
);

-- --- DATOS DE PRUEBA ---

-- Usuarios (Contraseña '1234' - ¡solo para pruebas!)
INSERT INTO usuarios (username, password, rol) VALUES 
('admin', '1234', 'Admin'),
('sebav', '1234', 'Vendedor');

-- Categorías
INSERT INTO categorias (nombre) VALUES 
('Bebidas'),
('Snacks'),
('Abarrotes');

-- Productos
INSERT INTO productos (nombre, precio, stock, id_categoria) VALUES
('Coca-Cola 350ml', 1200.0, 100, 1),
('Papas Fritas Lays', 1500.0, 80, 2),
('Arroz Grado 1 1kg', 1300.0, 50, 3);
