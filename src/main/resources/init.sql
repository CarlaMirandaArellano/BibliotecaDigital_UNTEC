-- =============================================
-- Biblioteca Digital UNTEC — Script de inicio
-- =============================================

CREATE DATABASE IF NOT EXISTS biblioteca_untec
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE biblioteca_untec;

-- Tabla libros
CREATE TABLE IF NOT EXISTS libros (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    titulo     VARCHAR(150) NOT NULL,
    autor      VARCHAR(100) NOT NULL,
    isbn       VARCHAR(20),
    disponible BOOLEAN DEFAULT TRUE
);

-- Tabla usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nombre   VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Tabla prestamos
CREATE TABLE IF NOT EXISTS prestamos (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    libro_id         INT NOT NULL,
    usuario_id       INT NOT NULL,
    fecha_prestamo   DATE NOT NULL,
    fecha_devolucion DATE,
    CONSTRAINT fk_libro    FOREIGN KEY (libro_id)    REFERENCES libros(id),
    CONSTRAINT fk_usuario  FOREIGN KEY (usuario_id)  REFERENCES usuarios(id)
);

-- Datos de prueba
INSERT INTO usuarios (nombre, email, password) VALUES
('Admin', 'admin@untec.cl', 'admin123');

INSERT INTO libros (titulo, autor, isbn, disponible) VALUES
('La amortajada',                              'María Luisa Bombal',      '978-956-262-185-4', TRUE),
('La casa de los espíritus',                   'Isabel Allende',          '978-956-239-346-7', TRUE),
('Subterra',                                   'Baldomero Lillo',         '978-956-262-060-4', TRUE),
('El lugar sin límites',                       'José Donoso',             '978-956-239-021-3', TRUE),
('Veinte poemas de amor y una canción desesperada', 'Pablo Neruda',       '978-956-262-220-2', TRUE);
