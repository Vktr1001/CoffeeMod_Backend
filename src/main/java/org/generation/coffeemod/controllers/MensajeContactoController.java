package org.generation.coffeemod.controllers;

import org.generation.coffeemod.models.MensajeContacto;
import org.generation.coffeemod.services.MensajeContactoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffeemod/mensaje_contacto")
public class MensajeContactoController {

    private final MensajeContactoService service;

    public MensajeContactoController(MensajeContactoService service) {
        this.service = service;
    }

    @GetMapping
    public List<MensajeContacto> getMensajeContacto() {
        return service.getMensajeContacto();
    }

    @GetMapping("/{id}")
    public MensajeContacto getMensajeContacto(@PathVariable Integer id) {
        return service.getMensajeContacto(id);
    }

    @PostMapping
    public MensajeContacto addMensajeContacto(@RequestBody MensajeContacto mensajeContacto) {
        return service.addMensajeContacto(mensajeContacto);
    }

    @PutMapping("/{id}")
    public MensajeContacto updateMensajeContacto(
            @PathVariable Integer id,
            @RequestBody MensajeContacto mensajeContacto) {
        return service.updateMensajeContacto(id, mensajeContacto);
    }

    @DeleteMapping("/{id}")
    public MensajeContacto deleteMensajeContacto(@PathVariable Integer id) {
        return service.deleteMensajeContacto(id);
    }
}