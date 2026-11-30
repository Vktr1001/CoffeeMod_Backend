package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.BitacoraCambio;
import org.generation.coffeemod.services.BitacoraCambioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/bitacora")
public class BitacoraCambioController {

    private final BitacoraCambioService service;

    public BitacoraCambioController(BitacoraCambioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<BitacoraCambio>> getAllBitacoras() {
        return ResponseEntity.ok(service.getAllBitacoras());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BitacoraCambio> getBitacoraById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getBitacoraById(id));
    }

    @PostMapping
    public ResponseEntity<BitacoraCambio> addBitacora(@RequestBody BitacoraCambio bitacora) {
        BitacoraCambio creada = service.addBitacora(bitacora);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BitacoraCambio> updateBitacora(
            @PathVariable Integer id,
            @RequestBody BitacoraCambio bitacora) {
        return ResponseEntity.ok(service.updateBitacora(id, bitacora));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BitacoraCambio> deleteBitacora(@PathVariable Integer id) {
        return ResponseEntity.ok(service.deleteBitacora(id));
    }
}