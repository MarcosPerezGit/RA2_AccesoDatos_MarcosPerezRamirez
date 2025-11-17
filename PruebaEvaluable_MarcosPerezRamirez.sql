DROP DATABASE IF exists pruebaEvaluable;
CREATE DATABASE IF NOT EXISTS pruebaEvaluable;
USE pruebaEvaluable;

CREATE TABLE genero (
id_genero INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100)
);

CREATE TABLE libro (
id_libro INT AUTO_INCREMENT PRIMARY KEY,
id_genero INT,
nombre VARCHAR(100),
FOREIGN KEY (id_genero) REFERENCES genero(id_genero) 
);
CREATE TABLE cliente (
id_cliente INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100),
edad INT
);
CREATE TABLE pedido (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100)
);

CREATE TABLE venta (
id_venta INT AUTO_INCREMENT PRIMARY KEY,
detallePedido VARCHAR(100)
);


INSERT INTO genero (nombre) VALUES
                                                                                      ('genero1'),
                                                                                      ('genero2'),
                                                                                      ('genero3'),
                                                                                      ('genero4'),
                                                                                      ('genero5');



INSERT INTO libro (id_genero, nombre ) VALUES
                                                                                      (1, 'Libro1'),
                                                                                      (2, 'Libro2'),
                                                                                      (3, 'Libro3'),
                                                                                      (4, 'Libro4'),
                                                                                      (5, 'Libro5');
                                                                                      
INSERT INTO cliente (nombre, edad) VALUES
                                                                                      ('Marcos', 21),
                                                                                      ('Ivan', 20),
                                                                                      ('Rafael', 31),
                                                                                      ('Iker', 45),
                                                                                      ('Tovar', 75);   

INSERT INTO venta (detallePedido) VALUES
                                                                                      ('Detalle de Pedido 1'),
                                                                                      ('Detalle de Pedido 2'),
                                                                                      ('Detalle de Pedido 3'),
                                                                                      ('Detalle de Pedido 4'),
                                                                                      ('Detalle de Pedido 5');     
                                                                                      
SELECT * FROM libro;
SELECT * FROM genero;
SELECT * FROM venta;
SELECT * FROM cliente;

