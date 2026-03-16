# 🚲 bike-api

Uma API REST simples construída com **Java** ☕ e **Spring Boot** 🍃 para gerenciamento de bikes.  
Criada como projeto de aprendizado para praticar desenvolvimento backend e design de APIs REST.

> 🇺🇸 English version: [README.md](./README.md)

---

## Sobre

`bike-api` é um projeto backend de aprendizado que expõe uma interface HTTP RESTful para gerenciamento básico de bikes (criar e consultar). Os dados são armazenados em uma **lista em memória** — nenhum banco de dados é necessário para começar.

---

## Tecnologias

| Tecnologia        | Finalidade                            |
|-------------------|---------------------------------------|
| ☕ Java           | Linguagem de programação principal    |
| 🍃 Spring Boot    | Framework da aplicação                |
| 🪶 Maven          | Build e gerenciamento de dependências |
| 🔗 REST API       | Estilo arquitetural                   |
| 📦 JSON           | Formato de troca de dados             |

---

## Como Executar

### Pré-requisitos

- Java 17+
- Maven 3.8+

### Executar localmente

```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/bike-api.git
cd bike-api

# Build do projeto
mvn clean install

# Executar a aplicação
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

---

## Endpoints da API

| Método | Endpoint      | Descrição                    |
|--------|---------------|------------------------------|
| GET    | `/bikes`      | Retorna todas as bikes       |
| GET    | `/bikes/{id}` | Retorna uma bike pelo ID     |
| POST   | `/bikes`      | Cria uma nova bike           |

---

## Exemplos de Requisições

### Buscar todas as bikes

```http
GET /bikes
```

**Resposta `200 OK`:**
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

### Buscar uma bike por ID

```http
GET /bikes/1
```

**Resposta `200 OK`:**
```json
{
  "id": 1,
  "name": "Trek FX3",
  "brand": "Trek",
  "type": "Hybrid",
  "year": 2023
}
```

**Resposta `404 Not Found`** caso a bike não exista.

---

### Criar uma nova bike

```http
POST /bikes
Content-Type: application/json
```

**Corpo da requisição:**
```json
{
  "id": 3,
  "name": "Canyon Endurace",
  "brand": "Canyon",
  "type": "Road",
  "year": 2024
}
```

**Resposta `201 Created`:**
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

## Estrutura do Projeto

```
bike-api/
├── src/
│   └── main/
│       └── java/
│           └── com/example/bikeapi/
│               ├── BikeApiApplication.java   # Ponto de entrada
│               ├── controller/
│               │   └── BikeController.java   # Endpoints REST
│               ├── model/
│               │   └── Bike.java             # Entidade Bike
│               └── service/
│                   └── BikeService.java      # Regras de negócio
├── pom.xml
└── README.md
```

---

## Próximos Passos

- [ ] Adicionar `PUT /bikes/{id}` — atualizar uma bike
- [ ] Adicionar `DELETE /bikes/{id}` — deletar uma bike
- [ ] Integrar banco de dados persistente (ex: H2, PostgreSQL)
- [ ] Adicionar validação de entrada com `javax.validation`
- [ ] Adicionar testes unitários e de integração

---
