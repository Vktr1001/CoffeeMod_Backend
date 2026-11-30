package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.EstadoPedido;
import org.generation.coffeemod.services.EstadoPedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados-pedido")
public class EstadoPedidoController {

    private final EstadoPedidoService service;

    public EstadoPedidoController(EstadoPedidoService service) {
        this.service = service;
    }

    @GetMapping
    public List<EstadoPedido> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public EstadoPedido buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public EstadoPedido crear(@RequestBody EstadoPedido estado) {
        return service.crear(estado);
    }

    @PutMapping("/{id}")
    public EstadoPedido actualizar(@PathVariable Integer id, @RequestBody EstadoPedido estado) {
        return service.actualizar(id, estado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
