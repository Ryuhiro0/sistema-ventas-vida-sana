INSERT INTO inventario (sede_id, producto_id)
SELECT s.id, p.id
FROM sede s CROSS JOIN producto p
ON CONFLICT (sede_id, producto_id) DO NOTHING;