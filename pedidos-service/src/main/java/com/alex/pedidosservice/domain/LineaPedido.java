package com.alex.pedidosservice.domain;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public record LineaPedido(UUID id, UUID productoId, int cantidad, BigDecimal precioUnitario) {

    public LineaPedido {
        Objects.requireNonNull(id, "id obligatorio");
        Objects.requireNonNull(productoId, "productoId obligatorio");
        Objects.requireNonNull(precioUnitario, "precioUnitario obligatorio");
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        if (precioUnitario.signum() < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
    }

    public static LineaPedido nueva(UUID productoId, int cantidad, BigDecimal precioUnitario) {
        return new LineaPedido(UUID.randomUUID(), productoId, cantidad, precioUnitario);
    }

    public BigDecimal subtotal() {
        return precioUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}
