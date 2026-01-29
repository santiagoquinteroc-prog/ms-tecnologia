CREATE DATABASE IF NOT EXISTS tecnologia_db;

USE tecnologia_db;

CREATE TABLE IF NOT EXISTS tecnologias (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(50) NOT NULL,
  descripcion VARCHAR(90) NOT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_tecnologias_nombre (nombre)
);


