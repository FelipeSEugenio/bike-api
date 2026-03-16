# Bike Products API (bike-api)

Projeto simples de API REST para gerenciar produtos de bicicleta. Focado em aprendizado de backend em Java e futura integração com Salesforce.

## Stack Tecnológico
- Java (17)
- Spring Boot
- Maven
- REST API
- JSON

## Como executar
1. Requisitos: Java 17+ e Maven (ou use o wrapper).
2. Inicie a aplicação com: ./mvnw spring-boot:run
3. A aplicação inicia em: http://localhost:8080

## Exemplo de endpoint
- GET /api/bikes  (retorna lista vazia temporária)
- Exemplo: curl http://localhost:8080/api/bikes

## Estrutura de pacotes
- controller: exposição de endpoints REST.
- service: regras de negócio (esqueleto, sem implementação).
- model: modelos de domínio (POJOs).
- config: classes de configuração da aplicação.

## Observações
- Sem banco de dados por enquanto.
- Sem segurança ainda.
- Classes com esqueleto mínimo para facilitar evolução.
