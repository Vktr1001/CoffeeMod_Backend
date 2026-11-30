package org.generation.coffeemod.repositories;

import java.util.List;
import java.util.Optional;
import org.generation.coffeemod.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    Optional<Producto> findBySku(String sku);

    List<Producto> findByActivoTrue();
}
