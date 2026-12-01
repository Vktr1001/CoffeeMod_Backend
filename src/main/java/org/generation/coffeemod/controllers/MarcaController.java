package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.Marca;
import org.generation.coffeemod.services.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/marcas")
public class MarcaController {

    private final MarcaService service;

    public MarcaController(MarcaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Marca> getMarca() {
        return service.getMarca();
    }

    @GetMapping("/{id}")
    public Marca getMarca(@PathVariable Integer id) {
        return service.getMarca(id);
    }

    @PostMapping
    public Marca addMarca(@RequestBody Marca marca) {
        return service.addMarca(marca);
    }

    @PutMapping("/{id}")
    public Marca updateMarca(@PathVariable Integer id, @RequestBody Marca marca) {
        return service.updateMarca(id, marca);
    }

    @DeleteMapping("/{id}")
    public Marca deleteMarca(@PathVariable Integer id) {
        return service.deleteMarca(id);
    }
}
