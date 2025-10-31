# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Spring Boot 3.5.7 backend application for "Gamble Zero" built with Java 25. The project uses:
- **Spring Data JPA** for database access
- **PostgreSQL** as the database
- **Liquibase** for database migrations
- **Lombok** for boilerplate reduction
- **Testcontainers** for integration testing with PostgreSQL

Package structure: `com.dank_knight_and_tech.gamble_zero_be`

## Build and Run Commands

### Build the project
```bash
./mvnw clean install
```

### Run the application
```bash
./mvnw spring-boot:run
```

### Run all tests
```bash
./mvnw test
```

### Run a single test class
```bash
./mvnw test -Dtest=ClassName
```

### Run a single test method
```bash
./mvnw test -Dtest=ClassName#methodName
```

### Package the application
```bash
./mvnw package
```

## Testing Architecture

The project uses Testcontainers for integration tests:
- `TestcontainersConfiguration` provides a PostgreSQL container via `@ServiceConnection`
- Tests automatically spin up a PostgreSQL Docker container
- The container uses the `postgres:latest` image
- Ensure Docker is running before executing tests

## Database and Liquibase

- **Database**: PostgreSQL
- **Migrations**: Managed by Liquibase using YAML changesets
- **Connection**: Configured in `application.yml`

### Liquibase Structure
```
src/main/resources/db/changelog/
├── db.changelog-master.yml          # Master changelog file
└── changes/                         # Individual changeset files
    └── 001-initial-schema.yml       # Example changeset
```

### Adding New Database Changes
1. Create a new YAML file in `src/main/resources/db/changelog/changes/` (e.g., `002-add-new-table.yml`)
2. Add your changeset with a unique id and author
3. Include the new file in `db.changelog-master.yml` in sequential order
4. Changesets are executed in the order they appear in the master file

## Development Notes

- The project uses Lombok annotation processing configured in the Maven compiler plugin
- Java 25 is required for development
- Follow standard Spring Boot layered architecture patterns (controllers, services, repositories)
