package org.generation.coffeemod.services;

import org.generation.coffeemod.models.DetallePedido;
import org.generation.coffeemod.models.Pedido;
import org.generation.coffeemod.models.Producto;
import org.generation.coffeemod.repositories.DetallePedidoRepository;
import org.generation.coffeemod.repositories.PedidoRepository;
import org.generation.coffeemod.repositories.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;

    public DetallePedidoService(
            DetallePedidoRepository detallePedidoRepository,
            PedidoRepository pedidoRepository,
            ProductoRepository productoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }

    // Traer todos los detalles de pedido
    public List<DetallePedido> getAllDetallesPedido() {
        return detallePedidoRepository.findAll();
    }

    // Buscar un detalle por id
    public DetallePedido getDetallePedidoById(Integer id) {
        return detallePedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el detalle de pedido con id: " + id));
    }


    public DetallePedido addDetallePedido(DetallePedido detalle) {
        detalle.setId(null);

        if (detalle.getCantidad() == null || detalle.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        Integer pedidoId = (detalle.getPedido() != null) ? detalle.getPedido().getId() : null;
        if (pedidoId == null) {
            throw new IllegalArgumentException("El id del pedido es obligatorio");
        }

        Integer productoId = (detalle.getProducto() != null) ? detalle.getProducto().getId() : null;
        if (productoId == null) {
            throw new IllegalArgumentException("El id del producto es obligatorio");
        }

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el pedido con id: " + pedidoId));

        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + productoId));

        // Si no mandan precio unitario, se toma el precio actual del producto
        if (detalle.getPrecioUnitario() == null) {
            detalle.setPrecioUnitario(producto.getPrecio());
        }

        detalle.setPedido(pedido);
        detalle.setProducto(producto);
        return detallePedidoRepository.save(detalle);
    } // Guardar un detalle nuevo


    public DetallePedido updateDetallePedido(Integer id, DetallePedido datos) {
        DetallePedido detalle = getDetallePedidoById(id);

        if (datos.getCantidad() != null) {
            if (datos.getCantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
            }
            detalle.setCantidad(datos.getCantidad());
        }
        if (datos.getPrecioUnitario() != null) {
            detalle.setPrecioUnitario(datos.getPrecioUnitario());
        }
        if (datos.getPedido() != null && datos.getPedido().getId() != null) {
            Pedido pedido = pedidoRepository.findById(datos.getPedido().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el pedido con id: " + datos.getPedido().getId()));
            detalle.setPedido(pedido);
        }
        if (datos.getProducto() != null && datos.getProducto().getId() != null) {
            Producto producto = productoRepository.findById(datos.getProducto().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + datos.getProducto().getId()));
            detalle.setProducto(producto);
        }

        return detallePedidoRepository.save(detalle);
    } // Actualizar un detalle existente


    public DetallePedido deleteDetallePedido(Integer id) {
        DetallePedido detalle = getDetallePedidoById(id);
        detallePedidoRepository.delete(detalle);
        return detalle;
    } // Eliminar un detalle por id
}
