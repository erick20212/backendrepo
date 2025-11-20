package com.example.examen.service;

import com.example.examen.entity.Plato;

import java.util.List;
import java.util.Optional;

public interface PlatoService {
    // Crear o actualizar un plato
    Plato save(Plato plato);

    // Obtener un plato por su ID
    Optional<Plato> findById(Long id);

    // Obtener todos los platos
    List<Plato> findAll();

    // Eliminar un plato por su ID
    void deleteById(Long id);
}