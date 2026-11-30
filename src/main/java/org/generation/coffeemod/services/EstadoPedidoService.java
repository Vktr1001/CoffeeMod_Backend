package org.generation.coffeemod.services;

import org.generation.coffeemod.models.EstadoPedido;
import org.generation.coffeemod.repositories.EstadoPedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstadoPedidoService {

    private final EstadoPedidoRepository repository;

    public EstadoPedidoService(EstadoPedidoRepository repository) {
        this.repository = repository;
    }

    public List<EstadoPedido> listar() {
        return repository.findAll();
    }

    public EstadoPedido buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de pedido no encontrado"));
    }

    public EstadoPedido crear(EstadoPedido estado) {
        if (repository.existsByNombre(estado.getNombre())) {
            throw new RuntimeException("Ya existe un estado con ese nombre");
        }
        return repository.save(estado);
    }

    public EstadoPedido actualizar(Integer id, EstadoPedido datos) {
        EstadoPedido existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        return repository.save(existente);
    }

    public void eliminar(Integer id) {
        EstadoPedido existente = buscarPorId(id);
        repository.delete(existente);
    }
}
