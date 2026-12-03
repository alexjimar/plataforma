package com.alex.pedidosservice.infraestructure.persistence;

import com.alex.pedidosservice.domain.LineaPedido;
import com.alex.pedidosservice.domain.Pedido;
import com.alex.pedidosservice.domain.PedidoRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@Transactional
public class PedidoRepositoryAdapter implements PedidoRepository {

    private final PedidoJpaRepository jpa;

    public PedidoRepositoryAdapter(PedidoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        return aDominio(jpa.save(aEntidad(pedido)));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pedido> buscarPorId(UUID id) {
        return jpa.findById(id).map(this::aDominio);
    }

    private PedidoEntity aEntidad(Pedido p) {
        PedidoEntity e = new PedidoEntity();
        e.setId(p.getId());
        e.setClienteId(p.getClienteId());
        e.setEstado(p.getEstado());
        e.setTotal(p.total());
        e.setCreadoEn(p.getCreadoEn());
        p.getLineas().forEach(l -> {
            LineaPedidoEntity le = new LineaPedidoEntity();
            le.setId(l.id());
            le.setPedido(e);
            le.setProductoId(l.productoId());
            le.setCantidad(l.cantidad());
            le.setPrecioUnitario(l.precioUnitario());
            e.getLineas().add(le);
        });
        return e;
    }

    private Pedido aDominio(PedidoEntity e) {
        List<LineaPedido> lineas = e.getLineas().stream()
                .map(l -> new LineaPedido(l.getId(), l.getProductoId(),
                        l.getCantidad(), l.getPrecioUnitario()))
                .toList();
        return Pedido.reconstruir(e.getId(), e.getClienteId(), e.getEstado(),
                lineas, e.getCreadoEn());
    }
}
