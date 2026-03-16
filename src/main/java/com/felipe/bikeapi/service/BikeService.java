package com.felipe.bikeapi.service;

import com.felipe.bikeapi.model.Bike;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

// Camada de serviço (regras de negócio)
@Service
public class BikeService {

    // Armazena as bikes em memoria (sem banco)
    private final List<Bike> bikes = new ArrayList<>();
    // Gerador simples de IDs
    private final AtomicLong sequence = new AtomicLong(1);

    // Retorna todas as bikes
    public List<Bike> getAllBikes() {
        return new ArrayList<>(bikes); // evita expor a lista interna
    }

    // Busca bike por ID
    public Optional<Bike> getBikeById(Long id) {
        if (id == null) return Optional.empty();
        return bikes.stream().filter(b -> id.equals(b.getId())).findFirst();
    }

    // Cria uma nova bike (gera ID)
    public Bike createBike(Bike bike) {
        if (bike == null) {
            throw new IllegalArgumentException();
        }
        // Gera novo ID e adiciona
        bike.setId(sequence.getAndIncrement());
        bikes.add(bike);
        return bike;
    }
}
