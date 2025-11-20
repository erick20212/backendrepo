package com.example.examen.service;

import com.example.examen.entity.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteService {
    // Crear o actualizar un cliente
    Cliente save(Cliente cliente);

    // Obtener un cliente por su ID
    Optional<Cliente> findById(Long id);

    // Obtener todos los clientes
    List<Cliente> findAll();

    // Eliminar un cliente por su ID
    void deleteById(Long id);
}