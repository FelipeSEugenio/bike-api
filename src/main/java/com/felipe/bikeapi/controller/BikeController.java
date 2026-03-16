package com.felipe.bikeapi.controller;

import com.felipe.bikeapi.model.Bike;
import com.felipe.bikeapi.service.BikeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Camada de controle (endpoints REST)
@RestController
@RequestMapping("/bikes")
public class BikeController {

    private final BikeService bikeService;

    // Injeta o servico
    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    // GET /bikes - lista todas as bikes
    @GetMapping
    public ResponseEntity<List<Bike>> getAll() {
        return ResponseEntity.ok(bikeService.getAllBikes());
    }

    // GET /bikes/{id} - busca por id
    @GetMapping("/{id}")
    public ResponseEntity<Bike> getById(@PathVariable Long id) {
        return bikeService.getBikeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /bikes - cria nova bike
    @PostMapping
    public ResponseEntity<Bike> create(@RequestBody Bike bike) {
        Bike created = bikeService.createBike(bike);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
