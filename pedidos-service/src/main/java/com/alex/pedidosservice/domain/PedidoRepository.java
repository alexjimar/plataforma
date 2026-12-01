package com.alex.pedidosservice.domain;

import java.util.Optional;
import java.util.UUID;

public interface PedidoRepository {
    Pedido guardar(Pedido pedido);
    Optional<Pedido> buscarPorId(UUID id);
}
