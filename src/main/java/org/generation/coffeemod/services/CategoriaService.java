package org.generation.coffeemod.services;

import org.generation.coffeemod.models.Categoria;
import org.generation.coffeemod.repositories.CategoriaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> getAllCategorias() {
        return repository.findAll();
    }

    public Categoria getCategoriaById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoría no encontrada"));
    }

    public Categoria addCategoria(Categoria categoria) {
        return repository.save(categoria);
    }

    public Categoria updateCategoria(Integer id, Categoria datos) {
        Categoria categoria = getCategoriaById(id);
        categoria.setNombre(datos.getNombre());
        return repository.save(categoria);
    }

    public Categoria deleteCategoria(Integer id) {
        Categoria categoria = getCategoriaById(id);
        repository.delete(categoria);
        return categoria;
    }
}