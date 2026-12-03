package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Producto;
import org.generation.coffeemod.models.BitacoraCambio;
import org.generation.coffeemod.models.Categoria;
import org.generation.coffeemod.models.Marca;
import org.generation.coffeemod.repositories.AccionRepository;
import org.generation.coffeemod.repositories.BitacoraCambioRepository;
import org.generation.coffeemod.repositories.CategoriaRepository;
import org.generation.coffeemod.repositories.MarcaRepository;
import org.generation.coffeemod.repositories.ProductoRepository;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;
    private final BitacoraCambioRepository bitacoraRepository;
    private final AccionRepository accionRepository;
    private final UsuarioRepository usuarioRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository,
                           MarcaRepository marcaRepository, BitacoraCambioRepository bitacoraRepository,
                           AccionRepository accionRepository, UsuarioRepository usuarioRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
        this.bitacoraRepository = bitacoraRepository;
        this.accionRepository = accionRepository;
        this.usuarioRepository = usuarioRepository;
    } //constructor

    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    } // Traer todos los productos

    public Producto getProductoById(Integer id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + id));
    } // Buscar un producto por su id


    // Sin usuarioId (por ejemplo, desde Postman) se guarda igual, pero sin bitácora
    public Producto addProducto(Producto producto) {
        return addProducto(producto, null);
    }

    public Producto addProducto(Producto producto, Integer usuarioId) {
        producto.setId(null);
        if (producto.getSku() != null && productoRepository.findBySku(producto.getSku()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + producto.getSku());
        }
        if (producto.getActivo() == null) {
            producto.setActivo(true);
        }
        producto.setCategoria(cargarCategoria(producto.getCategoria()));
        producto.setMarca(cargarMarca(producto.getMarca()));

        Producto guardado = productoRepository.save(producto);
        registrar(usuarioId, guardado, "crear", null, null, guardado.getNombre(),
                "Alta del producto " + guardado.getNombre());
        return guardado;
    } // Guardar un producto nuevo


    public Producto updateProducto(Integer id, Producto datos) {
        return updateProducto(id, datos, null);
    }

    public Producto updateProducto(Integer id, Producto datos, Integer usuarioId) {
        Producto producto = getProductoById(id);

        if (datos.getSku() != null && !datos.getSku().equals(producto.getSku())
                && productoRepository.findBySku(datos.getSku()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + datos.getSku());
        }

        Categoria categoria = cargarCategoria(datos.getCategoria());
        Marca marca = cargarMarca(datos.getMarca());

        // Retro de Ro: se guarda en la bitácora qué campo cambió, con su valor anterior y el nuevo
        comparar(usuarioId, producto, "sku", producto.getSku(), datos.getSku());
        comparar(usuarioId, producto, "nombre", producto.getNombre(), datos.getNombre());
        comparar(usuarioId, producto, "descripcion", producto.getDescripcion(), datos.getDescripcion());
        comparar(usuarioId, producto, "precio", texto(producto.getPrecio()), texto(datos.getPrecio()));
        comparar(usuarioId, producto, "stock", texto(producto.getStock()), texto(datos.getStock()));
        comparar(usuarioId, producto, "nivel", producto.getNivel(), datos.getNivel());
        comparar(usuarioId, producto, "imagen_url", producto.getImagenUrl(), datos.getImagenUrl());
        comparar(usuarioId, producto, "categoria", nombre(producto.getCategoria()), nombre(categoria));
        comparar(usuarioId, producto, "marca", nombre(producto.getMarca()), nombre(marca));

        producto.setSku(datos.getSku());
        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setNivel(datos.getNivel());
        producto.setImagenUrl(datos.getImagenUrl());
        if (datos.getActivo() != null) {
            producto.setActivo(datos.getActivo());
        }
        producto.setCategoria(categoria);
        producto.setMarca(marca);

        return productoRepository.save(producto);
    } // Actualizar un producto existente


    public Producto deleteProducto(Integer id) {
        return deleteProducto(id, null);
    }

    public Producto deleteProducto(Integer id, Integer usuarioId) {
        Producto producto = getProductoById(id);
        // Borrado lógico: el producto puede estar en pedidos viejos, así que solo se desactiva
        producto.setActivo(false);
        Producto guardado = productoRepository.save(producto);
        registrar(usuarioId, guardado, "desactivar", "activo", "true", "false",
                "Se quitó de la tienda " + guardado.getNombre());
        return guardado;
    }// Desactivar un producto por su id (deja de verse en la tienda)


    // ===== Ayudantes =====

    private Categoria cargarCategoria(Categoria categoria) {
        if (categoria == null || categoria.getId() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
        return categoriaRepository.findById(categoria.getId())
                .orElseThrow(() -> new IllegalArgumentException("No existe la categoría con id: " + categoria.getId()));
    }

    private Marca cargarMarca(Marca marca) {
        if (marca == null || marca.getId() == null) {
            throw new IllegalArgumentException("La marca es obligatoria");
        }
        return marcaRepository.findById(marca.getId())
                .orElseThrow(() -> new IllegalArgumentException("No existe la marca con id: " + marca.getId()));
    }

    private void comparar(Integer usuarioId, Producto producto, String campo, String anterior, String nuevo) {
        if (!Objects.equals(anterior, nuevo)) {
            registrar(usuarioId, producto, "actualizar", campo, anterior, nuevo,
                    "Cambio de " + campo + " en " + producto.getNombre());
        }
    }

    private void registrar(Integer usuarioId, Producto producto, String nombreAccion, String campo,
                           String anterior, String nuevo, String detalle) {
        if (usuarioId == null) return;
        usuarioRepository.findById(usuarioId).ifPresent(usuario ->
                accionRepository.findByNombre(nombreAccion).ifPresent(accion -> {
                    BitacoraCambio cambio = new BitacoraCambio();
                    cambio.setUsuario(usuario);
                    cambio.setProducto(producto);
                    cambio.setAccion(accion);
                    cambio.setCampo(campo);
                    cambio.setValorAnterior(anterior);
                    cambio.setValorNuevo(nuevo);
                    cambio.setDetalle(detalle);
                    cambio.setFechaHora(LocalDateTime.now());
                    bitacoraRepository.save(cambio);
                }));
    }

    // BigDecimal: stripTrailingZeros para que 12900.00 y 12900 cuenten como iguales
    private String texto(BigDecimal valor) {
        return valor == null ? null : valor.stripTrailingZeros().toPlainString();
    }

    private String texto(Integer valor) {
        return valor == null ? null : String.valueOf(valor);
    }

    private String nombre(Categoria categoria) {
        return categoria == null ? null : categoria.getNombre();
    }

    private String nombre(Marca marca) {
        return marca == null ? null : marca.getNombre();
    }
}