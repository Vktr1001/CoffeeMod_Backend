package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.Producto;
import org.generation.coffeemod.services.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> getAllProductos() {
        return productoService.getAllProductos();
    }

    @GetMapping("/{id}")
    public Producto getProductoById(@PathVariable Integer id) {
        return productoService.getProductoById(id);
    }

    @PostMapping
    public Producto addProducto(@RequestBody Producto producto,
                                @RequestParam(required = false) Integer usuarioId) {
        return productoService.addProducto(producto, usuarioId);
    }

    @PutMapping("/{id}")
    public Producto updateProducto(@PathVariable Integer id, @RequestBody Producto producto,
                                   @RequestParam(required = false) Integer usuarioId) {
        return productoService.updateProducto(id, producto, usuarioId);
    }

    @DeleteMapping("/{id}")
    public Producto deleteProducto(@PathVariable Integer id,
                                   @RequestParam(required = false) Integer usuarioId) {
        return productoService.deleteProducto(id, usuarioId);
    }
}
