package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Direccion;
import org.generation.coffeemod.models.EstadoPedido;
import org.generation.coffeemod.models.Pedido;
import org.generation.coffeemod.models.Usuario;
import org.generation.coffeemod.repositories.DireccionRepository;
import org.generation.coffeemod.repositories.EstadoPedidoRepository;
import org.generation.coffeemod.repositories.PedidoRepository;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final DireccionRepository direccionRepository;
    private final EstadoPedidoRepository estadoPedidoRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            UsuarioRepository usuarioRepository,
            DireccionRepository direccionRepository,
            EstadoPedidoRepository estadoPedidoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.usuarioRepository = usuarioRepository;
        this.direccionRepository = direccionRepository;
        this.estadoPedidoRepository = estadoPedidoRepository;
    }

    // Traer todos los pedidos
    public List<Pedido> getAllPedidos() {
        return pedidoRepository.findAll();
    }

    // Buscar un pedido por id
    public Pedido getPedidoById(Integer id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el pedido con id: " + id));
    }

    // Guardar un pedido nuevo
    public Pedido addPedido(Pedido pedido) {
        pedido.setId(null);

        if (pedido.getFecha() == null) {
            pedido.setFecha(LocalDateTime.now());
        }

        Integer usuarioId = (pedido.getUsuario() != null) ? pedido.getUsuario().getId() : null;
        if (usuarioId == null) {
            throw new IllegalArgumentException("El id del usuario es obligatorio");
        }

        Integer direccionId = (pedido.getDireccion() != null) ? pedido.getDireccion().getId() : null;
        if (direccionId == null) {
            throw new IllegalArgumentException("El id de la dirección es obligatorio");
        }

        Integer estadoId = (pedido.getEstado() != null) ? pedido.getEstado().getId() : null;
        if (estadoId == null) {
            throw new IllegalArgumentException("El id del estado de pedido es obligatorio");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + usuarioId));

        Direccion direccion = direccionRepository.findById(direccionId)
                .orElseThrow(() -> new IllegalArgumentException("No existe la dirección con id: " + direccionId));

        EstadoPedido estado = estadoPedidoRepository.findById(estadoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el estado de pedido con id: " + estadoId));

        pedido.setUsuario(usuario);
        pedido.setDireccion(direccion);
        pedido.setEstado(estado);

        return pedidoRepository.save(pedido);
    }

    // Actualizar un pedido existente
    public Pedido updatePedido(Integer id, Pedido datos) {
        Pedido pedido = getPedidoById(id);

        if (datos.getTotal() != null) {
            pedido.setTotal(datos.getTotal());
        }
        if (datos.getUsuario() != null && datos.getUsuario().getId() != null) {
            Usuario usuario = usuarioRepository.findById(datos.getUsuario().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + datos.getUsuario().getId()));
            pedido.setUsuario(usuario);
        }
        if (datos.getDireccion() != null && datos.getDireccion().getId() != null) {
            Direccion direccion = direccionRepository.findById(datos.getDireccion().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe la dirección con id: " + datos.getDireccion().getId()));
            pedido.setDireccion(direccion);
        }
        if (datos.getEstado() != null && datos.getEstado().getId() != null) {
            EstadoPedido estado = estadoPedidoRepository.findById(datos.getEstado().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el estado de pedido con id: " + datos.getEstado().getId()));
            pedido.setEstado(estado);
        }

        return pedidoRepository.save(pedido);
    }

    // Eliminar un pedido por id
    public Pedido deletePedido(Integer id) {
        Pedido pedido = getPedidoById(id);
        pedidoRepository.delete(pedido);
        return pedido;
    }
}