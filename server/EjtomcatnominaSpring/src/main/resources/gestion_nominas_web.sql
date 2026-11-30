CREATE DATABASE IF NOT EXISTS gestion_nominas;
USE gestion_nominas;

CREATE TABLE IF NOT EXISTS empleados (
                                         id INT NOT NULL AUTO_INCREMENT,
                                         nombre VARCHAR(100) NOT NULL,
    dni VARCHAR(9) NOT NULL,
    sexo CHAR(1) DEFAULT NULL CHECK (sexo IN ('H','M')),
    categoria INT DEFAULT NULL CHECK (categoria BETWEEN 1 AND 10),
    anyos INT DEFAULT 0,
    PRIMARY KEY (id),
    UNIQUE KEY dni (dni)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO empleados (id, nombre, dni, sexo, categoria, anyos) VALUES
                                                      (30, 'James Cosling', '32000232G', 'M', 2, 7),
                                                                    (31, 'Ada Lovelace', '32000031R', 'H', 2, 2),
                                                                    (32, 'ale', '32000041A', 'H', 10, 5);

CREATE TABLE IF NOT EXISTS nominas (
                                       id INT NOT NULL AUTO_INCREMENT,
                                       empleado_id INT NOT NULL,
                                       sueldo DOUBLE NOT NULL,
                                       fecha_calculo DATE NOT NULL,
                                       PRIMARY KEY (id),
    KEY empleado_id (empleado_id),
    CONSTRAINT nominas_ibfk_1
    FOREIGN KEY (empleado_id)
    REFERENCES empleados (id)
    ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO nominas (id, empleado_id, sueldo, fecha_calculo) VALUES
                                                                 (26, 30, 105000, '2026-10-26'),
                                                                 (27, 31, 80000, '2026-10-26'),
                                                                 (28, 32, 255000, '2026-10-26');