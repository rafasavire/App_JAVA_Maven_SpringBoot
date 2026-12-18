package com.ejemplo.vuelos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ejemplo.vuelos.model.Vuelo;

@Repository
public interface VueloRepository extends JpaRepository<Vuelo, Long> {
    // JpaRepository ya incluye findAll(), que ejecuta SELECT * FROM vuelos
}
