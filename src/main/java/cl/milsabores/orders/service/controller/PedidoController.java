package cl.milsabores.orders.service.controller;

import cl.milsabores.orders.service.model.Pedido;
import cl.milsabores.orders.service.repository.PedidoRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoRepository repository;

    public PedidoController(PedidoRepository repository) {
        this.repository = repository;
    }

    // Listar todos los pedidos
    @GetMapping
    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    // Obtener pedido por id
    @GetMapping("/{id}")
    public Pedido obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
    }

    // Listar pedidos por usuario
    @GetMapping("/usuario/{usuarioId}")
    public List<Pedido> listarPorUsuario(@PathVariable Long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }

    // Crear un nuevo pedido
    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        if (pedido.getFechaCreacion() == null) {
            pedido.setFechaCreacion(LocalDateTime.now());
        }
        if (pedido.getEstado() == null) {
            pedido.setEstado("PENDIENTE");
        }
        return repository.save(pedido);
    }

    // Cambiar estado de un pedido (PENDIENTE / PREPARANDO / ENTREGADO)
    @PutMapping("/{id}/estado")
    public Pedido cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
        pedido.setEstado(estado);
        return repository.save(pedido);
    }
}
