package com.example.examen.controller;

import com.example.examen.entity.Plato;
import com.example.examen.service.PlatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;



@RestController
@RequestMapping("/api/platos")
public class PlatoController {

    @Autowired
    private PlatoService platoService;

    // Crear o actualizar un plato
    @PostMapping
    public ResponseEntity<Plato> crearPlato(@RequestBody Plato plato) {
        Plato savedPlato = platoService.save(plato);
        return new ResponseEntity<>(savedPlato, HttpStatus.CREATED);
    }

    // Obtener todos los platos
    @GetMapping
    public ResponseEntity<List<Plato>> obtenerPlatos() {
        List<Plato> platos = platoService.findAll();
        return new ResponseEntity<>(platos, HttpStatus.OK);
    }

    // Obtener un plato por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Plato> obtenerPlatoPorId(@PathVariable Long id) {
        Optional<Plato> plato = platoService.findById(id);
        return plato.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Eliminar un plato por su ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlato(@PathVariable Long id) {
        platoService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}