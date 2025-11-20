package com.example.examen.service;

import com.example.examen.entity.Pedido;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface PedidoService {
    // Crear o actualizar un pedido
    Pedido save(Pedido pedido);

    // Obtener un pedido por su ID
    Optional<Pedido> findById(Long id);

    // Obtener todos los pedidos
    List<Pedido> findAll();

    // Eliminar un pedido por su ID
    void deleteById(Long id);
}