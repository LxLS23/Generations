-- Crear la base de datos
CREATE DATABASE gestion_universidad;
USE gestion_universidad;

-- Tabla Generacion
CREATE TABLE generacion (
                            id_generacion INT AUTO_INCREMENT PRIMARY KEY,
                            numero_generacion VARCHAR(50) NOT NULL UNIQUE,
                            periodo_anio INT NOT NULL,
                            periodo_mes VARCHAR(20) NOT NULL
);

-- Tabla Carrera
CREATE TABLE carrera (
                         id_carrera INT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL UNIQUE
);

-- Tabla Especialidad
CREATE TABLE especialidad (
                              id_especialidad INT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(100) NOT NULL UNIQUE,
                              id_carrera INT NOT NULL,
                              FOREIGN KEY (id_carrera) REFERENCES carrera(id_carrera)
);

-- Tabla intermedia para la relación entre Generacion y Especialidad
CREATE TABLE generacion_especialidad (
                                         id_generacion_especialidad INT AUTO_INCREMENT PRIMARY KEY,
                                         id_generacion INT NOT NULL,
                                         id_especialidad INT NOT NULL,
                                         fecha_asignacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                         FOREIGN KEY (id_generacion) REFERENCES generacion(id_generacion),
                                         FOREIGN KEY (id_especialidad) REFERENCES especialidad(id_especialidad),
                                         UNIQUE KEY unique_asignacion (id_generacion, id_especialidad)
);


-- Insertar datos de ejemplo
INSERT INTO carrera (nombre) VALUES
                                 ('Ingeniería en Sistemas Computacionales'),
                                 ('Ingeniería Industrial'),
                                 ('Administración de Empresas'),
                                 ('Contaduría Pública');

INSERT INTO especialidad (nombre, id_carrera) VALUES
                                                  ('Desarrollo de Software', 1),
                                                  ('Redes y Telecomunicaciones', 1),
                                                  ('Inteligencia Artificial', 1),
                                                  ('Producción', 2),
                                                  ('Calidad', 2),
                                                  ('Finanzas', 3),
                                                  ('Marketing', 3),
                                                  ('Auditoría', 4),
                                                  ('Fiscal', 4);

INSERT INTO generacion (numero_generacion, periodo_anio, periodo_mes) VALUES
                                                                          ('2024A', 2024, 'Enero'),
                                                                          ('2024B', 2024, 'Julio');