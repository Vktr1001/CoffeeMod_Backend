package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.EstadoPedido;
import org.generation.coffeemod.services.EstadoPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/estados-pedido")
public class EstadoPedidoController {

    private final EstadoPedidoService service;

    public EstadoPedidoController(EstadoPedidoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EstadoPedido>> getAllEstados() {
        return ResponseEntity.ok(service.getAllEstados());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoPedido> getEstadoById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getEstadoById(id));
    }

    @PostMapping
    public ResponseEntity<EstadoPedido> addEstado(@RequestBody EstadoPedido estado) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addEstado(estado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoPedido> updateEstado(@PathVariable Integer id,
                                                     @RequestBody EstadoPedido estado) {
        return ResponseEntity.ok(service.updateEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EstadoPedido> deleteEstado(@PathVariable Integer id) {
        return ResponseEntity.ok(service.deleteEstado(id));
    }
}