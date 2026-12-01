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
        if (producto.getActivo() == null) {
            producto.setActivo(true);
        }
        return productoRepository.save(producto);
    } // Guardar un producto nuevo


    public Producto updateProducto(Integer id, Producto datos) {
        Producto producto = getProductoById(id);

        producto.setSku(datos.getSku());
        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setNivel(datos.getNivel());
        producto.setImagenUrl(datos.getImagenUrl());
        producto.setActivo(datos.getActivo());
        producto.setCategoria(datos.getCategoria());
        producto.setMarca(datos.getMarca());

        return productoRepository.save(producto);
    } // Actualizar un producto existente


    public Producto deleteProducto(Integer id) {
        Producto producto = getProductoById(id);
        productoRepository.delete(producto);
        return producto;
    }// Eliminar un producto por su id
}