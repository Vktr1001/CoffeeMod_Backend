package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.Accion;
import org.generation.coffeemod.services.AccionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/acciones")
public class AccionController {
    //inyecta el service
    private final AccionService accionService;

    //constructor con nombre igual a la clase
    public AccionController(AccionService accionService) {
        this.accionService = accionService;
    }

    //listar las acciones implementadas de service
    @GetMapping
    public List<Accion> listar() {
        return accionService.listar();
    }

    //obtener la accion por id consultado
    @GetMapping("/{id}")
    public Accion obtener(@PathVariable Integer id) {
        return accionService.obtener(id);
    }

    //metodo post para crear accion desde el service
    @PostMapping
    public ResponseEntity<Accion> crear(@RequestBody Accion accion) {
        //retorna un respondseentity de http de tipo created en el body desde service
        return ResponseEntity.status(HttpStatus.CREATED).body(accionService.crear(accion));
    }

    //actualiza la accion consultando el id
    @PutMapping("/{id}")
    public Accion actualizar(@PathVariable Integer id, @RequestBody Accion accion) {
        return accionService.actualizar(id, accion);
    }

    //eliminar por id desde id consultado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        accionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
