package com.utags.peliculas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.utags.peliculas.modelo.PeliculaService;

@SpringBootTest
class CatalogoPeliculasApplicationTests {

    @Autowired
    private PeliculaService servicio;

    @Test
    void cargaLasPeliculasIniciales() {
        assertEquals(5, servicio.listar(null).size());
    }

    @Test
    void buscaPorTitulo() {
        assertEquals(1, servicio.listar("matrix").size());
    }
}
