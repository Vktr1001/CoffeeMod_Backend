package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Marca;
import org.generation.coffeemod.repositories.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarcaService {

    private final MarcaRepository repository;

    public MarcaService(MarcaRepository repository) {
        this.repository = repository;
    }

    public List<Marca> getMarca() {
        return repository.findAll();
    } // Traer todas las marcas


    public Marca getMarca(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("La marca con el id [" + id + "] no existe"));
    } // Buscar una marca por id


    public Marca addMarca(Marca marca) {
        Optional<Marca> existente = repository.findByNombre(marca.getNombre());

        if (existente.isPresent()) {
            throw new IllegalArgumentException("Ya existe una marca con el nombre [" + marca.getNombre() + "]");
        }

        return repository.save(marca);
    }// Guardar una marca nueva si no existe el nombre


    public Marca updateMarca(Integer id, Marca marca) {
        Marca actual = getMarca(id);

        if (marca.getNombre() != null && !marca.getNombre().isEmpty()) {
            actual.setNombre(marca.getNombre());
        }

        return repository.save(actual);
    }// Actualizar una marca existente


    public Marca deleteMarca(Integer id) {
        Marca actual = getMarca(id);
        repository.delete(actual);
        return actual;
    }// Eliminar una marca por id

}
