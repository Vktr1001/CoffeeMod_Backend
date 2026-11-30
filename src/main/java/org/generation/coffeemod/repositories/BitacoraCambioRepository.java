package org.generation.coffeemod.repositories;

import org.generation.coffeemod.models.BitacoraCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BitacoraCambioRepository extends JpaRepository<BitacoraCambio, Integer> {}
