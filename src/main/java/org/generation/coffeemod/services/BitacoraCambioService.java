package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Accion;
import org.generation.coffeemod.models.BitacoraCambio;
import org.generation.coffeemod.models.Producto;
import org.generation.coffeemod.models.Usuario;
import org.generation.coffeemod.repositories.AccionRepository;
import org.generation.coffeemod.repositories.BitacoraCambioRepository;
import org.generation.coffeemod.repositories.ProductoRepository;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BitacoraCambioService {

    private final BitacoraCambioRepository bitacoraCambioRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final AccionRepository accionRepository;

    public BitacoraCambioService(
            BitacoraCambioRepository bitacoraCambioRepository,
            UsuarioRepository usuarioRepository,
            ProductoRepository productoRepository,
            AccionRepository accionRepository) {
        this.bitacoraCambioRepository = bitacoraCambioRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.accionRepository = accionRepository;
    }

    // Traer todos los registros de la bitácora
    public List<BitacoraCambio> getAllBitacoras() {
        return bitacoraCambioRepository.findAll();
    }

    // Buscar un registro por id
    public BitacoraCambio getBitacoraById(Integer id) {
        return bitacoraCambioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el registro de bitácora con id: " + id));
    }

    // Guardar un registro nuevo
    public BitacoraCambio addBitacora(BitacoraCambio bitacora) {
        bitacora.setId(null);

        if (bitacora.getFechaHora() == null) {
            bitacora.setFechaHora(LocalDateTime.now());
        }

        Integer usuarioId = (bitacora.getUsuario() != null) ? bitacora.getUsuario().getId() : null;
        if (usuarioId == null) {
            throw new IllegalArgumentException("El id del usuario es obligatorio");
        }

        Integer productoId = (bitacora.getProducto() != null) ? bitacora.getProducto().getId() : null;
        if (productoId == null) {
            throw new IllegalArgumentException("El id del producto es obligatorio");
        }

        Integer accionId = (bitacora.getAccion() != null) ? bitacora.getAccion().getId() : null;
        if (accionId == null) {
            throw new IllegalArgumentException("El id de la acción es obligatorio");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + usuarioId));

        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + productoId));

        Accion accion = accionRepository.findById(accionId)
                .orElseThrow(() -> new IllegalArgumentException("No existe la acción con id: " + accionId));

        bitacora.setUsuario(usuario);
        bitacora.setProducto(producto);
        bitacora.setAccion(accion);

        return bitacoraCambioRepository.save(bitacora);
    }

    // Actualizar un registro existente
    public BitacoraCambio updateBitacora(Integer id, BitacoraCambio datos) {
        BitacoraCambio bitacora = getBitacoraById(id);

        if (datos.getDetalle() != null) {
            bitacora.setDetalle(datos.getDetalle());
        }
        if (datos.getFechaHora() != null) {
            bitacora.setFechaHora(datos.getFechaHora());
        }
        if (datos.getUsuario() != null && datos.getUsuario().getId() != null) {
            Usuario usuario = usuarioRepository.findById(datos.getUsuario().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + datos.getUsuario().getId()));
            bitacora.setUsuario(usuario);
        }
        if (datos.getProducto() != null && datos.getProducto().getId() != null) {
            Producto producto = productoRepository.findById(datos.getProducto().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + datos.getProducto().getId()));
            bitacora.setProducto(producto);
        }
        if (datos.getAccion() != null && datos.getAccion().getId() != null) {
            Accion accion = accionRepository.findById(datos.getAccion().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe la acción con id: " + datos.getAccion().getId()));
            bitacora.setAccion(accion);
        }

        return bitacoraCambioRepository.save(bitacora);
    }

    // Eliminar un registro por id
    public BitacoraCambio deleteBitacora(Integer id) {
        BitacoraCambio bitacora = getBitacoraById(id);
        bitacoraCambioRepository.delete(bitacora);
        return bitacora;
    }
}