CREATE TABLE pedidos (
                         id         UUID PRIMARY KEY,
                         cliente_id UUID NOT NULL,
                         estado     VARCHAR(20) NOT NULL,
                         total      NUMERIC(12,2) NOT NULL,
                         creado_en  TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE lineas_pedido (
                               id              UUID PRIMARY KEY,
                               pedido_id       UUID NOT NULL REFERENCES pedidos(id),
                               producto_id     UUID NOT NULL,
                               cantidad        INTEGER NOT NULL CHECK (cantidad > 0),
                               precio_unitario NUMERIC(12,2) NOT NULL
);