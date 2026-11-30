English | [Italiano](README.it.md)

# EcoTrack – Backend

EcoTrack backend: the server that manages bins, zones and reports to optimize waste collection routes.

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![ActiveMQ](https://img.shields.io/badge/ActiveMQ-D22128?logo=apache&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?logo=swagger&logoColor=black)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)
![REST API](https://img.shields.io/badge/REST%20API-555555)
![Microservices](https://img.shields.io/badge/Microservices-555555)

**Authors:** Eglantin Jani ([@eglantinjani](https://github.com/eglantinjani)), Salvatore Gesualdo ([@salvatoregesualdo](https://github.com/salvatoregesualdo)), Gledjan Meta ([@GledianMeta](https://github.com/GledianMeta)), Pietro Pappalepore ([@Darkheart298](https://github.com/Darkheart298))

**Period:** November 2024 – January 2025

## Context

Web and Android app developed with my team for the **Software Architecture and Pattern Design** course. EcoTrack has a web app for waste collectors and an Android app for users.

## Features

- Waste collector login with JWT
- Bins with filling and battery level, grouped by zone
- Routes to the fullest bins by waste type
- User reports forwarded to the mailer with ActiveMQ
- Daily check of unavailable or low battery bins
- API documentation with Swagger

## Installation

Requirements: Java 17, MySQL and ActiveMQ.

```bash
git clone https://github.com/ecotrack-project/ecotrack-backend.git
cd ecotrack-backend
```

Fill in the MySQL and ActiveMQ passwords in `src/main/resources/application.properties` and create `src/main/java/com/ecotrack/backend/private.key` with the key used to sign JWT tokens.

## Usage

```bash
./mvnw spring-boot:run
```

The server runs on `http://localhost:8080`, the API docs are at `/swagger-ui/index.html`.

## Data

MySQL database with collectors, zones, bins, waste types, reports and notifications. `database_initialization.sql` loads the zones and initial data.

## Versions

| Branch | Content |
|---|---|
| [`main`](../../tree/main) | Final version |
| [`exam`](../../tree/exam) | Version presented at the exam |

## Structure

```
ecotrack-backend/
├── src/main/java/com/ecotrack/backend/
│   ├── controller/                      # REST API
│   ├── entity/                          # database tables
│   ├── service/                         # business logic
│   ├── security/                        # JWT and permissions
│   ├── producer/                        # messages to the mailer
│   └── validation/                      # input validation
├── database_initialization.sql          # zones and initial data
├── Dockerfile
└── pom.xml
```

## License

MIT
