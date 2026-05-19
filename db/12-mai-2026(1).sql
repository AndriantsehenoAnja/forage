CREATE TABLE type_devis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE devis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    demande_id INT NOT NULL,
    type_devis_id INT NOT NULL,
    FOREIGN KEY (demande_id) REFERENCES demande(id),
    FOREIGN KEY (type_devis_id) REFERENCES type_devis(id)
);

CREATE TABLE contenu_devis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    devis_id INT NOT NULL,
    name VARCHAR(255) NOT NULL,
    quantity INT NOT NULL,
    description TEXT,
    montant DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (devis_id) REFERENCES devis(id)
);

INSERT INTO type_devis (name) VALUES
('etude'),
('forage');