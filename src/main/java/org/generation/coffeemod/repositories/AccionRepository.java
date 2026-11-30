package org.generation.coffeemod.repositories;

import org.generation.coffeemod.models.Accion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import java.util.Optional;

@Repository
public interface AccionRepository extends JpaRepository<Accion, Integer> {
    Optional<Accion> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}
