package com.alex.pedidosservice.application;

import com.alex.pedidosservice.domain.LineaPedido;
import com.alex.pedidosservice.domain.Pedido;
import com.alex.pedidosservice.domain.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CrearPedidoService {

    private final PedidoRepository pedidoRepository;

    public CrearPedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Transactional
    public Pedido ejecutar(CrearPedidoComando comando) {
        List<LineaPedido> lineas = comando.lineas().stream()
                .map(l -> LineaPedido.nueva(l.productoId(), l.cantidad(), l.precioUnitario()))
                .toList();

        Pedido pedido = Pedido.crear(comando.clienteId(), lineas);
        return pedidoRepository.guardar(pedido);
    }
}
