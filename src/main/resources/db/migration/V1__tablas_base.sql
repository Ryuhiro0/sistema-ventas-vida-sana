CREATE TABLE sede (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre         VARCHAR(80)  NOT NULL UNIQUE,
    ciudad         VARCHAR(80)  NOT NULL,
    direccion      VARCHAR(150),
    telefono       VARCHAR(20),
    es_principal   BOOLEAN      NOT NULL DEFAULT FALSE,
    gestiona_pagos BOOLEAN      NOT NULL DEFAULT FALSE,
    activo         BOOLEAN      NOT NULL DEFAULT TRUE,
    creado_en      TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE TABLE usuario (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre         VARCHAR(100) NOT NULL,
    email          VARCHAR(120) NOT NULL UNIQUE,
    password_hash  VARCHAR(100) NOT NULL,
    rol            VARCHAR(20)  NOT NULL CHECK (rol IN ('ADMIN', 'SECRETARIO', 'SUPERVISOR')),
    sede_id        BIGINT REFERENCES sede (id),
    activo         BOOLEAN      NOT NULL DEFAULT TRUE,
    creado_en      TIMESTAMP    NOT NULL DEFAULT NOW(),
    CONSTRAINT usuario_sede_obligatoria CHECK (rol = 'ADMIN' OR sede_id IS NOT NULL)
);

CREATE TABLE periodo (
    anio    INTEGER PRIMARY KEY,
    actual  BOOLEAN NOT NULL DEFAULT FALSE
);
CREATE UNIQUE INDEX periodo_un_solo_actual ON periodo (actual) WHERE actual;

CREATE TABLE producto (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre     VARCHAR(80) NOT NULL UNIQUE,
    foto_url   VARCHAR(255),
    activo     BOOLEAN     NOT NULL DEFAULT TRUE,
    creado_en  TIMESTAMP   NOT NULL DEFAULT NOW()
);

CREATE TABLE precio_credito (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    valor          NUMERIC(12,2) NOT NULL CHECK (valor > 0),
    vigente_desde  DATE          NOT NULL UNIQUE
);

CREATE TABLE inventario (
    sede_id       BIGINT  NOT NULL REFERENCES sede (id),
    producto_id   BIGINT  NOT NULL REFERENCES producto (id),
    cantidad      INTEGER NOT NULL DEFAULT 0 CHECK (cantidad >= 0),
    stock_minimo  INTEGER NOT NULL DEFAULT 5 CHECK (stock_minimo >= 0),
    PRIMARY KEY (sede_id, producto_id)
);
