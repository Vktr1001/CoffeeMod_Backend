package org.generation.coffeemod.services;

import org.generation.coffeemod.dto.CheckoutRequest;
import org.generation.coffeemod.dto.CheckoutResponse;
import org.generation.coffeemod.models.*;
import org.generation.coffeemod.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Convierte el carrito en un pedido real: guarda la dirección, el pedido, su detalle y descuenta el stock
@Service
public class CheckoutService {

    private static final String ESTADO_INICIAL = "pendiente";

    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final DireccionRepository direccionRepository;
    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;
    private final EstadoPedidoRepository estadoPedidoRepository;

    public CheckoutService(UsuarioRepository usuarioRepository, ProductoRepository productoRepository,
                           DireccionRepository direccionRepository, PedidoRepository pedidoRepository,
                           DetallePedidoRepository detallePedidoRepository,
                           EstadoPedidoRepository estadoPedidoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.direccionRepository = direccionRepository;
        this.pedidoRepository = pedidoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
        this.estadoPedidoRepository = estadoPedidoRepository;
    }

    // @Transactional: si algo falla (por ejemplo, no hay stock), no se guarda nada
    @Transactional
    public CheckoutResponse confirmar(CheckoutRequest datos) {
        if (datos == null || datos.usuarioId() == null) {
            throw new IllegalArgumentException("Inicia sesión para comprar");
        }
        if (datos.items() == null || datos.items().isEmpty()) {
            throw new IllegalArgumentException("El carrito está vacío");
        }
        CheckoutRequest.DireccionEnvio envio = datos.direccion();
        if (envio == null || vacio(envio.estado()) || vacio(envio.ciudad()) || vacio(envio.calle())
                || vacio(envio.numeroExterior()) || vacio(envio.codigoPostal())) {
            throw new IllegalArgumentException("Completa la dirección de envío");
        }
        if (!envio.codigoPostal().trim().matches("\\d{5}")) {
            throw new IllegalArgumentException("El código postal debe tener 5 dígitos");
        }

        Usuario usuario = usuarioRepository.findById(datos.usuarioId())
                .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + datos.usuarioId()));

        EstadoPedido estado = estadoPedidoRepository.findByNombre(ESTADO_INICIAL)
                .orElseThrow(() -> new IllegalArgumentException("No existe el estado de pedido: " + ESTADO_INICIAL));

        // 1. Revisar stock y calcular el total antes de guardar
        List<DetallePedido> detalles = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        for (CheckoutRequest.Item item : datos.items()) {
            if (item.productoId() == null || item.cantidad() == null || item.cantidad() < 1) {
                throw new IllegalArgumentException("Cantidad inválida en el carrito");
            }
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + item.productoId()));
            if (Boolean.FALSE.equals(producto.getActivo())) {
                throw new IllegalArgumentException("El producto " + producto.getNombre() + " ya no está disponible");
            }
            if (producto.getStock() < item.cantidad()) {
                throw new IllegalArgumentException("Solo quedan " + producto.getStock() + " piezas de " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - item.cantidad());

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalles.add(detalle);

            total = total.add(producto.getPrecio().multiply(BigDecimal.valueOf(item.cantidad())));
        }

        // 2. Guardar la dirección de envío
        Direccion direccion = new Direccion();
        direccion.setUsuario(usuario);
        direccion.setPais("México");
        direccion.setEstado(envio.estado().trim());
        direccion.setCiudad(envio.ciudad().trim());
        direccion.setColonia(envio.colonia());
        direccion.setCalle(envio.calle().trim());
        direccion.setNumeroExterior(envio.numeroExterior().trim());
        direccion.setNumeroInterior(envio.numeroInterior());
        direccion.setCodigoPostal(envio.codigoPostal().trim());
        direccion = direccionRepository.save(direccion);

        // 3. Guardar el pedido y su detalle
        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setDireccion(direccion);
        pedido.setEstado(estado);
        pedido.setFecha(LocalDateTime.now());
        pedido.setTotal(total);
        pedido = pedidoRepository.save(pedido);

        for (DetallePedido detalle : detalles) {
            detalle.setPedido(pedido);
            detallePedidoRepository.save(detalle);
            productoRepository.save(detalle.getProducto());
        }

        return new CheckoutResponse(pedido.getId(), total, estado.getNombre());
    }

    private boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
