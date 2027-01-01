# spring-boot-hibernate

[![Java CI with Gradle](https://github.com/hendisantika/spring-boot-hibernate/actions/workflows/gradle.yml/badge.svg)](https://github.com/hendisantika/spring-boot-hibernate/actions/workflows/gradle.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2-6DB33F?logo=springboot)
![Gradle](https://img.shields.io/badge/Gradle-9.9-02303A?logo=gradle)
[![Renovate](https://img.shields.io/badge/renovate-enabled-brightgreen?logo=renovatebot)](https://docs.renovatebot.com/)

Sample reactive REST API (Spring WebFlux) backed by Spring Data JPA / Hibernate, with entity auditing
(Spring Data JPA auditing + Hibernate Envers) on an in-memory H2 database.

## Tech Stack

- Java 25 (Gradle toolchain)
- Spring Boot 4.2 (WebFlux, Data JPA, Data Envers)
- Hibernate 7 + Jakarta Persistence
- Jackson 3 (`jackson-datatype-hibernate7` for lazy-loading aware serialization)
- H2 in-memory database
- Lombok
- Gradle 9 (wrapper included)

## Requirements

- JDK 25

## Things to do

1. Clone this project: `git clone https://github.com/hendisantika/spring-boot-hibernate.git`
2. Go to its folder: `cd spring-boot-hibernate`
3. Run the tests & build: `./gradlew clean build`
4. Run the project: `./gradlew bootRun`

The application starts on http://localhost:8080.

## API Endpoints

| Method | Path                         | Description                          |
|--------|------------------------------|--------------------------------------|
| GET    | `/universities`              | List all universities                |
| POST   | `/universities`              | Create a university                  |
| GET    | `/students`                  | List all students                    |
| POST   | `/universities/{id}/student` | Create a student in a university     |

### Examples

```bash
# Create a university
curl -X POST http://localhost:8080/universities \
  -H 'Content-Type: application/json' \
  -d '{"name":"ITB","city":"Bandung"}'

# Add a student to university with id 1
curl -X POST http://localhost:8080/universities/1/student \
  -H 'Content-Type: application/json' \
  -d '{"name":"Hendi"}'

# List data
curl http://localhost:8080/universities
curl http://localhost:8080/students
```

## CI

GitHub Actions ([`.github/workflows/gradle.yml`](.github/workflows/gradle.yml)) builds and tests the project with
JDK 25 (Temurin) on every push and pull request to `master`, and submits the dependency graph.

## Dependency Updates

Dependencies (Gradle & GitHub Actions) are kept up to date by [Renovate](https://docs.renovatebot.com/)
— see [`renovate.json`](renovate.json). Renovate runs **weekly, every Monday at 05:00 (Asia/Jakarta)**.
