INSERT INTO type_alerte(name) VALUES
('rouge'),
('vert');

INSERT INTO parametre(status1, status2, duree, type_alerte_id) VALUES
(1, 2, '01:00:00', 1),
(2, 3, '02:00:00', 2),
(2, 3, '00:35:00', 2);

INSERT INTO heureDeTravail(depart, fin) VALUES
('08:00:00', '17:00:00');
