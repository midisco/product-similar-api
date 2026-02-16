# Product Similar API

Microservicio desarrollado en Spring Boot que muestra productos similares.

## Requisitos

- Java 17+
- Maven
- Docker (para mocks)

## Ejecutar aplicación

mvn clean spring-boot:run

## Endpoint principal

GET /product/{productId}/similar

Ejemplo:

http://localhost:8080/product/1/similar

## Arquitectura

- Controller
- Service
- API Client
- Model

## Levantar mocks

```bash
docker compose up -d 

