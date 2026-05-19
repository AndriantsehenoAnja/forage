CREATE DATABASE forage;
USE forage;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
CREATE TABLE client (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    contact VARCHAR(21) NOT NULL,
    address VARCHAR(255) NOT NULL
);

CREATE TABLE region (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE district (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    region_id INT NOT NULL,
    FOREIGN KEY (region_id) REFERENCES region(id)
);

CREATE TABLE commune (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    district_id INT NOT NULL,
    FOREIGN KEY (district_id) REFERENCES district(id)
);

CREATE TABLE demande(
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    commune_id INT NOT NULL,
    lieu VARCHAR(255) NOT NULL,
    FOREIGN KEY (client_id) REFERENCES client(id),
    FOREIGN KEY (commune_id) REFERENCES commune(id)
);

CREATE TABLE status (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE demandestatus (    
    id INT AUTO_INCREMENT PRIMARY KEY,
    demande_id INT NOT NULL,
    status_id INT NOT NULL,
    date_action DATETIME NOT NULL,
    observations TEXT,
    user_id INT NOT NULL,
    FOREIGN KEY (demande_id) REFERENCES demande(id),
    FOREIGN KEY (status_id) REFERENCES status(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);