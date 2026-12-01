package org.generation.coffeemod.repositories;

import org.generation.coffeemod.models.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstadoPedidoRepository extends JpaRepository<EstadoPedido, Integer> {

    //puede existir o no existir
    Optional<EstadoPedido> findByNombre(String nombre);
    //declarar como booleano
    boolean existsByNombre(String nombre);
}
