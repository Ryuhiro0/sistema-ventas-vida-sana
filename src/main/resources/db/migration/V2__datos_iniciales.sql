INSERT INTO periodo (anio, actual) VALUES (2026, TRUE);

INSERT INTO sede (nombre, ciudad, es_principal) VALUES
    ('Villavicencio', 'Villavicencio', TRUE),
    ('Santa Marta',   'Santa Marta',   FALSE),
    ('Granada',       'Granada',       FALSE);

INSERT INTO producto (nombre) VALUES
    ('Clorofila'), ('Moringa'), ('Naturet'), ('Omega 3'), ('Calcio + D3'),
    ('Yacón'), ('Calostro'), ('Natupro'), ('Colágeno'), ('Fibra'),
    ('Maca'), ('Fósforo'), ('Sureplus'), ('Baby Lay'), ('Huevo de pato');

INSERT INTO precio_credito (valor, vigente_desde) VALUES (135000, '2026-01-01');

INSERT INTO inventario (sede_id, producto_id)
SELECT s.id, p.id FROM sede s CROSS JOIN producto p;
