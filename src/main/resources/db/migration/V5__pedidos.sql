
CREATE TABLE pedido (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sede_id         BIGINT       NOT NULL REFERENCES sede (id),
    estado          VARCHAR(20)  NOT NULL CHECK (estado IN ('PENDIENTE', 'APROBADO', 'ENVIADO', 'RECIBIDO', 'RECHAZADO', 'CANCELADO')),
    nota            VARCHAR(300),
    motivo_rechazo  VARCHAR(300),
    creado_por      BIGINT       NOT NULL REFERENCES usuario (id),
    creado_en       TIMESTAMP    NOT NULL,
    actualizado_en  TIMESTAMP    NOT NULL
);

CREATE INDEX idx_pedido_sede_estado ON pedido (sede_id, estado);

CREATE TABLE pedido_detalle (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    pedido_id    BIGINT   NOT NULL REFERENCES pedido (id) ON DELETE CASCADE,
    producto_id  BIGINT   NOT NULL REFERENCES producto (id),
    cantidad     INTEGER  NOT NULL CHECK (cantidad > 0),
    UNIQUE (pedido_id, producto_id)
);