package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Producto;
import org.generation.coffeemod.repositories.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    } //constructor

    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    } // Traer todos los productos

    public Producto getProductoById(Integer id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el producto con id: " + id));
    } // Buscar un producto por su id


    public Producto addProducto(Producto producto) {
        producto.setId(null);
        if (producto.getSku() != null && productoRepository.findBySku(producto.getSku()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + producto.getSku());
        }
        if (producto.getActivo() == null) {
            producto.setActivo(true);
        }
        return productoRepository.save(producto);
    } // Guardar un producto nuevo


    public Producto updateProducto(Integer id, Producto datos) {
        Producto producto = getProductoById(id);

        if (datos.getSku() != null && !datos.getSku().equals(producto.getSku())
                && productoRepository.findBySku(datos.getSku()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + datos.getSku());
        }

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
        producto.setCategoria(datos.getCategoria());
        producto.setMarca(datos.getMarca());

        return productoRepository.save(producto);
    } // Actualizar un producto existente


    public Producto deleteProducto(Integer id) {
        Producto producto = getProductoById(id);
        // Borrado lógico: el producto puede estar en pedidos viejos, así que solo se desactiva
        producto.setActivo(false);
        return productoRepository.save(producto);
    }// Desactivar un producto por su id (deja de verse en la tienda)
}