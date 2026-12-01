package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.Rol;
import org.generation.coffeemod.services.RolService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/roles")
public class RolController {

    private final RolService service;

    public RolController(RolService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Rol>> getAllRoles() {
        return ResponseEntity.ok(service.getAllRoles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rol> getRolById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getRolById(id));
    }

    @PostMapping
    public ResponseEntity<Rol> addRol(@RequestBody Rol rol) {
        Rol creado = service.addRol(rol);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rol> updateRol(
            @PathVariable Integer id,
            @RequestBody Rol rol) {
        return ResponseEntity.ok(service.updateRol(id, rol));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Rol> deleteRol(@PathVariable Integer id) {
        return ResponseEntity.ok(service.deleteRol(id));
    }
}