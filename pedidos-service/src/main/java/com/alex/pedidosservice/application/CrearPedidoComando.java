package com.alex.pedidosservice.application;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CrearPedidoComando(UUID clienteId, List<LineaComando> lineas) {

    public record LineaComando(UUID productoId, int cantidad, BigDecimal precioUnitario) {
    }
}
