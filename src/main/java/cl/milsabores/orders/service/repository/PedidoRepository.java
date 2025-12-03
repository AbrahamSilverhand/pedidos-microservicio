package cl.milsabores.orders.service.repository;

import cl.milsabores.orders.service.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // para listar pedidos por usuario
    List<Pedido> findByUsuarioId(Long usuarioId);
}
