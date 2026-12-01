package org.generation.coffeemod.services;

import org.generation.coffeemod.models.MensajeContacto;
import org.generation.coffeemod.repositories.MensajeContactoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MensajeContactoService {

    private final MensajeContactoRepository repository;

    public MensajeContactoService(MensajeContactoRepository repository) {
        this.repository = repository;
    }


    public List<MensajeContacto> getMensajeContacto() {
        return repository.findAll();
    } // Traer todos los mensajes de contacto


    public MensajeContacto getMensajeContacto(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el mensaje de contacto con el id [" + id + "]"));
    } // Buscar un mensaje por id


    public MensajeContacto addMensajeContacto(MensajeContacto mensajeContacto) {
        mensajeContacto.setId(null);
        if (mensajeContacto.getFecha() == null) {
            mensajeContacto.setFecha(LocalDateTime.now());
        }
        return repository.save(mensajeContacto);
    } // Guardar un mensaje nuevo


    public MensajeContacto updateMensajeContacto(Integer id, MensajeContacto datosActualizados) {
        MensajeContacto existente = getMensajeContacto(id);

        if (datosActualizados.getNombre() != null) {
            existente.setNombre(datosActualizados.getNombre());
        }
        if (datosActualizados.getCorreo() != null) {
            existente.setCorreo(datosActualizados.getCorreo());
        }
        if (datosActualizados.getMensaje() != null) {
            existente.setMensaje(datosActualizados.getMensaje());
        }

        return repository.save(existente);
    } // Actualizar un mensaje existente


    public MensajeContacto deleteMensajeContacto(Integer id) {
        MensajeContacto existente = getMensajeContacto(id);
        repository.delete(existente);
        return existente;
    } // Eliminar un mensaje por id
}
