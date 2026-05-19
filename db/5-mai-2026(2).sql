INSERT INTO region (name) VALUES
('Analamanga'),
('Vakinankaratra'),
('Atsinanana');

INSERT INTO district (name, region_id) VALUES
('Antananarivo Atsimondrano', 1),
('Antananarivo Avaradrano', 1),
('Antsirabe I', 2),
('Toamasina I', 3);

INSERT INTO commune (name, district_id) VALUES
('Fianarantsoa', 1),
('Ambohidratrimo', 2),
('Antsirabe Ville', 3),
('Toamasina Ville', 4);

INSERT INTO users (username, password) VALUES
('admin', '1234'),
('agent1', '1234'),
('agent2', '1234'); 

INSERT INTO client (name, email, contact, address) VALUES
('Rakoto Jean', 'rakoto@gmail.com', '0341234567', 'Antananarivo'),
('Rabe Marie', 'rabe@gmail.com', '0339876543', 'Antsirabe'),
('Andry Paul', 'andry@gmail.com', '0321112233', 'Toamasina');

INSERT INTO demande (client_id, commune_id, lieu) VALUES
(1, 1, 'Ambanidia'),
(2, 3, 'Antsirabe Centre'),
(3, 4, 'Tanambao V');

INSERT INTO status (name) VALUES
('demande recue'),
('demande devis etude envoyee'),
('demande devis etude acceptee'),
('demande devis etude refusee'),
('demande devis forage envoyee'),
('demande devis forage acceptee'),
('demande devis forage refusee');



