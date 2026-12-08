package com.utags.peliculas.modelo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * MODELO: acceso a la base de datos. Spring genera la implementación automáticamente.
 */
public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {

    List<Pelicula> findAllByOrderByTituloAsc();

    List<Pelicula> findByTituloContainingIgnoreCaseOrderByTituloAsc(String titulo);
}
