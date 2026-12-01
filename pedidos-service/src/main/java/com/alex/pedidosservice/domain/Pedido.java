package com.alex.pedidosservice.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Pedido {

    private final UUID id;
    private final UUID clienteId;
    private final EstadoPedido estado;
    private final List<LineaPedido> lineas;
    private final Instant creadoEn;

    private Pedido(UUID id, UUID clienteId, EstadoPedido estado,
                   List<LineaPedido> lineas, Instant creadoEn) {
        this.id = Objects.requireNonNull(id);
        this.clienteId = Objects.requireNonNull(clienteId);
        this.estado = Objects.requireNonNull(estado);
        this.lineas = List.copyOf(lineas);
        this.creadoEn = Objects.requireNonNull(creadoEn);
    }

    public static Pedido crear(UUID clienteId, List<LineaPedido> lineas) {
        if (lineas == null || lineas.isEmpty()) {
            throw new IllegalArgumentException("Un pedido necesita al menos una línea");
        }
        return new Pedido(UUID.randomUUID(), clienteId, EstadoPedido.CREADO, lineas, Instant.now());
    }

    public static Pedido reconstruir(UUID id, UUID clienteId, EstadoPedido estado,
                                     List<LineaPedido> lineas, Instant creadoEn) {
        return new Pedido(id, clienteId, estado, lineas, creadoEn);
    }

    public BigDecimal total() {
        return lineas.stream()
                .map(LineaPedido::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public UUID getId() { return id; }
    public UUID getClienteId() { return clienteId; }
    public EstadoPedido getEstado() { return estado; }
    public List<LineaPedido> getLineas() { return lineas; }
    public Instant getCreadoEn() { return creadoEn; }
}
