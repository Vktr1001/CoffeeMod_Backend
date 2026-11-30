package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.Direccion;
import org.generation.coffeemod.services.DireccionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/direcciones")
public class DireccionController {

    private final DireccionService service;

    public DireccionController(DireccionService service){
        this.service = service;
    } // constructor

    @GetMapping
    public ResponseEntity<List<Direccion>> getAllDirecciones(){
        return ResponseEntity.ok(service.getAllDirecciones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Direccion> getDireccionById(@PathVariable Integer id){
        return ResponseEntity.ok(service.getDireccionById(id));
    }

    @PostMapping
    public ResponseEntity<Direccion> addDireccion(@RequestBody Direccion direccion){
        Direccion creada = service.addDireccion(direccion);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DireccionService> updateDireccion(@PathVariable Integer id, @RequestBody Direccion direccion){
        return ResponseEntity.ok(service.updateDireccion(id, direccion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Direccion> deleteDireccion(@PathVariable Integer id){
        return ResponseEntity.ok(service.deleteDireccion(id));
    }
}
