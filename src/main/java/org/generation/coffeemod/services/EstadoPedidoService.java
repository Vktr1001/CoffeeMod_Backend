package org.generation.coffeemod.services;

import org.generation.coffeemod.models.EstadoPedido;
import org.generation.coffeemod.repositories.EstadoPedidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EstadoPedidoService {

    private final EstadoPedidoRepository repository;

    public EstadoPedidoService(EstadoPedidoRepository repository) {
        this.repository = repository;
    }

    public List<EstadoPedido> getAllEstados() {
        return repository.findAll();
    }

    public EstadoPedido getEstadoById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Estado no encontrado"));
    }

    public EstadoPedido addEstado(EstadoPedido estado) {
        estado.setId(null);
        return repository.save(estado);
    }

    public EstadoPedido updateEstado(Integer id, EstadoPedido datos) {
        EstadoPedido estado = getEstadoById(id);
        estado.setNombre(datos.getNombre());
        return repository.save(estado);
    }

    public EstadoPedido deleteEstado(Integer id) {
        EstadoPedido estado = getEstadoById(id);
        repository.delete(estado);
        return estado;
    }
}