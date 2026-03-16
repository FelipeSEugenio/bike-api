package com.felipe.bikeapi.model;

// Modelo simples de Bike (sem persistência)
public class Bike {
    // Identificador único
    private Long id;
    // Nome do produto
    private String name;
    // Preço do produto
    private Double price;

    // Construtor padrão
    public Bike() {}

    // Construtor completo
    public Bike(Long id, String name, Double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters e Setters básicos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
