CREATE TABLE type_alerte (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);
CREATE TABLE parametre(
    id INT AUTO_INCREMENT PRIMARY KEY,
    status1 INT,
    status2 INT,
    duree time,
    type_alerte_id INT,
    FOREIGN KEY (status1) REFERENCES status(id),
    FOREIGN KEY (status2) REFERENCES status(id),
    FOREIGN KEY (type_alerte_id) REFERENCES type_alerte(id)
);

CREATE TABLE heureDeTravail (
    id INT AUTO_INCREMENT PRIMARY KEY,
    depart TIME NOT NULL,
    fin TIME NOT NULL
);

