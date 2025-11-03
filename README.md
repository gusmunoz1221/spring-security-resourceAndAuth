# RosaNegra Security

This repository contains two separate projects for implementing security in Spring Boot:

1. **Authorization Server**: Handles authentication and issues JWT tokens.
2. **Resource Server**: Consumes the tokens issued by the Authorization Server and secures the endpoints.

## Structure

- `authorization-server/`: Spring Boot project that functions as the Authorization Server (OAuth2 + JWT + OpenID Connect).
- `resource-server/`: Spring Boot project that functions as the Resource Server (protects endpoints using JWT issued by the Authorization Server).

## Requirements

- Java 21
- Maven
- Docker (optional, for running PostgreSQL locally)
- PostgreSQL 15+

## How to run the projects

### 1. Database

You can start the database using Docker:

```bash
docker-compose up in the proyect authotizatonServer
