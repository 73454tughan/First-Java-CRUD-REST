# First Java CRUD REST

**Student ID:** 73454 (Tughan Bulut Kurtulus)

A simple REST API built with Spring Boot (in-memory storage, no database required).

## Run the application

```bash
mvnw.cmd spring-boot:run
```

The app starts on **http://localhost:8080**

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| POST | /api/customers | Create a new customer |
| PUT | /api/customers/{id} | Update a customer |
| DELETE | /api/customers/{id} | Delete a customer |
| GET | /api/customers?name=John | Filter by name |
| GET | /api/customers/statistics | Get statistics (partner endpoint) |
| GET | /api/info | Application information |

## Example requests

```bash
curl http://localhost:8080/api/customers
curl http://localhost:8080/api/customers/1
curl -X POST http://localhost:8080/api/customers -H "Content-Type: application/json" -d '{"firstName":"John","lastName":"Doe","email":"john@example.com"}'
curl -X PUT http://localhost:8080/api/customers/1 -H "Content-Type: application/json" -d '{"firstName":"Jane","lastName":"Doe","email":"jane@example.com"}'
curl -X DELETE http://localhost:8080/api/customers/1
curl "http://localhost:8080/api/customers?name=John"
curl http://localhost:8080/api/customers/statistics
curl http://localhost:8080/api/info
```

## Pull Requests

- Partner PR (Cihan 70407 → this repo): https://github.com/73454tughan/First-Java-CRUD-REST/pull/1
- My PR (Tughan 73454 → Cihan's repo): https://github.com/0CEK9/First-Java-CRUD-REST/pull/1