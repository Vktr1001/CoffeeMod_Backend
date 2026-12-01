package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Direccion;
import org.generation.coffeemod.models.Usuario;
import org.generation.coffeemod.repositories.DireccionRepository;
import org.generation.coffeemod.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DireccionService {

    private final DireccionRepository direccionRepository;
    private final UsuarioRepository usuarioRepository;

    public DireccionService(DireccionRepository direccionRepository, UsuarioRepository usuarioRepository){
        this.direccionRepository = direccionRepository;
        this.usuarioRepository = usuarioRepository;
    }


    public List<Direccion> getAllDirecciones() {
        return direccionRepository.findAll();
    } //Traer todas las direcciones

    public Direccion getDireccionById(Integer id) {
        return direccionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe la dirección con id: " + id));
    } //Buscar una direccion por id

    public Direccion addDireccion(Direccion direccion) {
        direccion.setId(null);

        Integer usuarioId = (direccion.getUsuario() != null) ? direccion.getUsuario().getId() : null;
        if (usuarioId == null) {
            throw new IllegalArgumentException("El id del usuario es obligatorio");
        }

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + usuarioId));

        direccion.setUsuario(usuario);
        return direccionRepository.save(direccion);
    } //Guardar una direccion nueva


    public Direccion updateDireccion(Integer id, Direccion datos) {
        Direccion direccion = getDireccionById(id);

        if (datos.getPais() != null) {
            direccion.setPais(datos.getPais());
        }
        if (datos.getEstado() != null) {
            direccion.setEstado(datos.getEstado());
        }
        if (datos.getCiudad() != null) {
            direccion.setCiudad(datos.getCiudad());
        }
        if (datos.getColonia() != null) {
            direccion.setColonia(datos.getColonia());
        }
        if (datos.getCalle() != null) {
            direccion.setCalle(datos.getCalle());
        }
        if (datos.getNumeroExterior() != null) {
            direccion.setNumeroExterior(datos.getNumeroExterior());
        }
        if (datos.getNumeroInterior() != null) {
            direccion.setNumeroInterior(datos.getNumeroInterior());
        }
        if (datos.getCodigoPostal() != null) {
            direccion.setCodigoPostal(datos.getCodigoPostal());
        }
        if (datos.getUsuario() != null && datos.getUsuario().getId() != null) {
            Usuario usuario = usuarioRepository.findById(datos.getUsuario().getId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el usuario con id: " + datos.getUsuario().getId()));
            direccion.setUsuario(usuario);
        }

        return direccionRepository.save(direccion);
    }

    public Direccion deleteDireccion(Integer id) {
        Direccion direccion = getDireccionById(id);
        direccionRepository.delete(direccion);
        return direccion;
    }
}
