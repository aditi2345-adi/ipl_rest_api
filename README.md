# IPL REST API

A Spring Boot REST API starter project for IPL teams and players.

## Features
- Get all teams
- Get a team by ID
- Get players by team
- Add a new player
- JSON responses using Spring Web

## Tech stack
- Java 17
- Spring Boot 3
- Spring Web
- Maven

## How to run
```bash
cd ipl-rest-api
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## Endpoints
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/teams` | List all teams |
| GET | `/api/teams/{id}` | Get one team |
| GET | `/api/teams/{id}/players` | List players of a team |
| POST | `/api/players` | Add a player |

Example POST body:
```json
{
  "name": "Example Player",
  "teamId": 1,
  "role": "Batter"
}
```

## Future improvements
- Connect MySQL with Spring Data JPA and Hibernate
- Add validation and exception handling
- Add Swagger/OpenAPI documentation
- Add unit tests
