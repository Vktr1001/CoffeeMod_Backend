package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.DetallePedido;
import org.generation.coffeemod.services.DetallePedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/detalle-pedido")
public class DetallePedidoController {

    private final DetallePedidoService service;

    public DetallePedidoController(DetallePedidoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DetallePedido>> getAllDetallesPedido() {
        return ResponseEntity.ok(service.getAllDetallesPedido());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetallePedido> getDetallePedidoById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getDetallePedidoById(id));
    }

    @PostMapping
    public ResponseEntity<DetallePedido> addDetallePedido(@RequestBody DetallePedido detalle) {
        DetallePedido creado = service.addDetallePedido(detalle);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetallePedido> updateDetallePedido(
            @PathVariable Integer id,
            @RequestBody DetallePedido detalle) {
        return ResponseEntity.ok(service.updateDetallePedido(id, detalle));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DetallePedido> deleteDetallePedido(@PathVariable Integer id) {
        return ResponseEntity.ok(service.deleteDetallePedido(id));
    }
}