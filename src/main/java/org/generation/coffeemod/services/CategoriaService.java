package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Categoria;
import org.generation.coffeemod.repositories.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Categoria buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    public Categoria crear(Categoria categoria) {
        if (repository.existsByNombre(categoria.getNombre())) {
            throw new RuntimeException("Ya existe una categoría con ese nombre");
        }
        return repository.save(categoria);
    }

    public Categoria actualizar(Integer id, Categoria datos) {
        Categoria existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        return repository.save(existente);
    }

    public void eliminar(Integer id) {
        Categoria existente = buscarPorId(id);
        repository.delete(existente);
    }
}