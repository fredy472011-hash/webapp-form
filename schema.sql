-- Esquema de la base cursojava
-- Uso:  mysql -u root -p cursojava < schema.sql

CREATE TABLE IF NOT EXISTS clientes (
  idCliente INT AUTO_INCREMENT PRIMARY KEY,
  username  VARCHAR(100) NOT NULL,
  password  VARCHAR(100) NOT NULL,
  email     VARCHAR(100) NOT NULL,
  pais      VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS relacionClienteLenguajes (
  idLenguaje INT AUTO_INCREMENT PRIMARY KEY,
  idCliente  INT,
  lenguajeDeProgramacion VARCHAR(100) NOT NULL,
  FOREIGN KEY (idCliente) REFERENCES clientes(idCliente)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS relacionClienteRoles (
  idRol     INT AUTO_INCREMENT PRIMARY KEY,
  idCliente INT,
  rol       VARCHAR(100) NOT NULL,
  FOREIGN KEY (idCliente) REFERENCES clientes(idCliente)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS relacionClienteIdioma (
  idIdioma  INT AUTO_INCREMENT PRIMARY KEY,
  idCliente INT,
  idioma    VARCHAR(100) NOT NULL,
  FOREIGN KEY (idCliente) REFERENCES clientes(idCliente)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
