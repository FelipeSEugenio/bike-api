# 🚲 bike-api

A simple REST API built with **Java** ☕ and **Spring Boot** 🍃 for managing bikes.  
Created as a learning project to practice backend development and REST API design.

> 🇧🇷 Versão em Português: [README.pt-br.md](./README.pt-br.md)

---




## About

`bike-api` is a learning-oriented backend project that exposes a RESTful HTTP interface for basic bike management (create and retrieve). Data is stored in an **in-memory list** — no database required to get started.

---

## Tech Stack

| Technology        | Purpose                         |
|-------------------|---------------------------------|
| ☕ Java           | Primary programming language    |
| 🍃 Spring Boot    | Application framework           |
| 🪶 Maven          | Build and dependency management |
| 🔗 REST API       | Architectural style             |
| 📦 JSON           | Data exchange format            |

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+

### Run locally

```bash
# Clone the repository
git clone https://github.com/your-username/bike-api.git
cd bike-api

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## API Endpoints

| Method | Endpoint      | Description           |
|--------|---------------|-----------------------|
| GET    | `/bikes`      | Returns all bikes     |
| GET    | `/bikes/{id}` | Returns a bike by ID  |
| POST   | `/bikes`      | Creates a new bike    |

---

## Example Requests

### Get all bikes

```http
GET /bikes
```

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "name": "Trek FX3",
    "brand": "Trek",
    "type": "Hybrid",
    "year": 2023
  },
  {
    "id": 2,
    "name": "Specialized Allez",
    "brand": "Specialized",
    "type": "Road",
    "year": 2022
  }
]
```

---

### Get a bike by ID

```http
GET /bikes/1
```

**Response `200 OK`:**
```json
{
  "id": 1,
  "name": "Trek FX3",
  "brand": "Trek",
  "type": "Hybrid",
  "year": 2023
}
```

**Response `404 Not Found`** if the bike does not exist.

---

### Create a new bike

```http
POST /bikes
Content-Type: application/json
```

**Request body:**
```json
{
  "id": 3,
  "name": "Canyon Endurace",
  "brand": "Canyon",
  "type": "Road",
  "year": 2024
}
```

**Response `201 Created`:**
```json
{
  "id": 3,
  "name": "Canyon Endurace",
  "brand": "Canyon",
  "type": "Road",
  "year": 2024
}
```

---

## Project Structure

```
bike-api/
├── src/
│   └── main/
│       └── java/
│           └── com/example/bikeapi/
│               ├── BikeApiApplication.java   # Entry point
│               ├── controller/
│               │   └── BikeController.java   # REST endpoints
│               ├── model/
│               │   └── Bike.java             # Bike entity
│               └── service/
│                   └── BikeService.java      # Business logic
├── pom.xml
└── README.md
```

---

## Roadmap

- [ ] Add `PUT /bikes/{id}` — update a bike
- [ ] Add `DELETE /bikes/{id}` — delete a bike
- [ ] Integrate a persistent database (e.g. H2, PostgreSQL)
- [ ] Add input validation with `javax.validation`
- [ ] Add unit and integration tests

---
