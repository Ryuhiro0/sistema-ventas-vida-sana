CREATE TABLE movimiento_inventario (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sede_id      BIGINT       NOT NULL REFERENCES sede (id),
    producto_id  BIGINT       NOT NULL REFERENCES producto (id),
    tipo         VARCHAR(20)  NOT NULL CHECK (tipo IN ('ENTRADA', 'VENTA', 'DEVOLUCION', 'PERDIDA', 'AJUSTE')),
    cantidad     INTEGER      NOT NULL CHECK (cantidad <> 0),
    saldo        INTEGER      NOT NULL CHECK (saldo >= 0),
    nota         VARCHAR(200),
    usuario_id   BIGINT       NOT NULL REFERENCES usuario (id),
    creado_en    TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_movimiento_sede_fecha ON movimiento_inventario (sede_id, creado_en DESC);
