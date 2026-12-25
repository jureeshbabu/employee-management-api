# Employee Management REST API

Spring Boot 2.7 (Java 8) REST API with Spring Data JPA, MySQL, Redis caching, validation, pagination/sorting and Swagger/OpenAPI.

## Architecture
```mermaid
flowchart LR
  Client -->|REST JSON| Controller --> Service --> Repository --> MySQL[(MySQL)]
  Service -->|@Cacheable| Redis[(Redis Cache)]
  Controller -.-> Swagger[Swagger UI / OpenAPI]
```

## Features
- CRUD for employees with Bean Validation and a global exception handler (400/404/500 JSON)
- Pagination and sorting (`page`, `size`, `sortBy`, `direction`)
- Redis-backed cache abstraction (`@Cacheable/@CachePut/@CacheEvict`); tests use a simple in-memory cache, so no Redis is needed for `mvn test`
- Swagger UI at `/swagger-ui.html`, OpenAPI JSON at `/v3/api-docs`
- Config via environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `REDIS_HOST`) — no secrets in code

## Database schema
`employees(id BIGINT PK auto-increment, name VARCHAR NOT NULL, email VARCHAR UNIQUE NOT NULL, department VARCHAR, designation VARCHAR, salary DOUBLE)`

## Endpoints
| Method | Path | Description |
|---|---|---|
| POST | `/api/employees` | Create (201) |
| GET | `/api/employees/{id}` | Get by id (cached) |
| GET | `/api/employees?page=0&size=10&sortBy=name&direction=asc` | Paginated list |
| PUT | `/api/employees/{id}` | Update |
| DELETE | `/api/employees/{id}` | Delete (204) |

Sample request:
```bash
curl -X POST localhost:8080/api/employees -H "Content-Type: application/json" \
  -d '{"name":"Ravi","email":"ravi@example.com","department":"Engineering","designation":"Developer","salary":600000}'
```
Sample response `201`:
```json
{"id":1,"name":"Ravi","email":"ravi@example.com","department":"Engineering","designation":"Developer","salary":600000.0}
```

## Run
```bash
mvn test                 # H2 + simple cache, no MySQL/Redis needed
docker compose up --build  # app + MySQL + Redis
```
Postman collection: `postman/employee-management-api.postman_collection.json`

## Author
Kolli Jureesh Babu — Java Backend Developer, Hyderabad.
