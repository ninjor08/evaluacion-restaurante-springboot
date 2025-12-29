package com.spring_app.repositorio;

import com.spring_app.entidad.Plato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlatoRepositorio extends JpaRepository<Plato, Long> {
    List<Plato> findByCategoriaIgnoreCase(String categoria);
}

