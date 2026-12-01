package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Rol;
import org.generation.coffeemod.repositories.RolRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolService {

    private final RolRepository repository;

    public RolService(RolRepository repository) {
        this.repository = repository;
    }


    public List<Rol> getAllRoles() {
        return repository.findAll();
    }  // Traer todos los roles


    public Rol getRolById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe el rol con id: " + id));
    } // Buscar un rol por id


    public Rol addRol(Rol rol) {
        rol.setId(null);

        if (rol.getNombre() == null || rol.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del rol es obligatorio");
        }

        Optional<Rol> existente = repository.findByNombre(rol.getNombre());
        if (existente.isPresent()) {
            throw new IllegalArgumentException("Ya existe un rol con el nombre [" + rol.getNombre() + "]");
        }

        return repository.save(rol);
    } // Guardar un rol nuevo evitando nombres duplicados


    public Rol updateRol(Integer id, Rol datos) {
        Rol actual = getRolById(id);

        if (datos.getNombre() != null && !datos.getNombre().isBlank()) {
            actual.setNombre(datos.getNombre());
        }

        return repository.save(actual);
    } // Actualizar un rol existente

    public Rol deleteRol(Integer id) {
        Rol actual = getRolById(id);
        repository.delete(actual);
        return actual;
    } // Eliminar un rol por id
}