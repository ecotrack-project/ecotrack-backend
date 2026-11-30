[English](README.md) | Italiano

# EcoTrack – Backend

Backend EcoTrack, il server che gestisce cassonetti, zone e segnalazioni per ottimizzare i percorsi di raccolta dei rifiuti.

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![ActiveMQ](https://img.shields.io/badge/ActiveMQ-D22128?logo=apache&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?logo=jsonwebtokens&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?logo=swagger&logoColor=black)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)
![REST API](https://img.shields.io/badge/REST%20API-555555)
![Microservizi](https://img.shields.io/badge/Microservizi-555555)

**Autori:** Eglantin Jani ([@eglantinjani](https://github.com/eglantinjani)), Salvatore Gesualdo ([@salvatoregesualdo](https://github.com/salvatoregesualdo)), Gledjan Meta ([@GledianMeta](https://github.com/GledianMeta)), Pietro Pappalepore ([@Darkheart298](https://github.com/Darkheart298))

**Periodo:** novembre 2024 – gennaio 2025

## Contesto

Progetto sviluppato in team per il corso **Software Architecture and Pattern Design**. EcoTrack è formato da una web app per gli operatori della raccolta e da un'app Android per gli utenti.

## Funzionalità

- Login degli operatori con JWT
- Cassonetti con livello di riempimento e batteria, divisi per zone
- Percorsi verso i cassonetti più pieni per tipo di rifiuto
- Segnalazioni degli utenti inoltrate al mailer con ActiveMQ
- Controllo giornaliero dei cassonetti non disponibili o con batteria scarica
- Documentazione delle API con Swagger

## Installazione

Requisiti: Java 17, MySQL e ActiveMQ.

```bash
git clone https://github.com/ecotrack-project/ecotrack-backend.git
cd ecotrack-backend
```

Inserisci le password di MySQL e ActiveMQ in `src/main/resources/application.properties` e crea il file `src/main/java/com/ecotrack/backend/private.key` con la chiave per firmare i token JWT.

## Uso

```bash
./mvnw spring-boot:run
```

Il server parte su `http://localhost:8080`, la documentazione delle API è su `/swagger-ui/index.html`.

## Dati

Database MySQL con operatori, zone, cassonetti, tipi di rifiuto, segnalazioni e notifiche. `database_initialization.sql` carica le zone e i dati iniziali.

## Versioni

| Branch | Contenuto |
|---|---|
| [`main`](../../tree/main) | Versione finale |
| [`exam`](../../tree/exam) | Versione presentata all'esame |

## Struttura

```
ecotrack-backend/
├── src/main/java/com/ecotrack/backend/
│   ├── controller/                      # API REST
│   ├── entity/                          # tabelle del database
│   ├── service/                         # logica
│   ├── security/                        # JWT e permessi
│   ├── producer/                        # messaggi verso il mailer
│   └── validation/                      # controlli sui dati
├── database_initialization.sql          # zone e dati iniziali
├── Dockerfile
└── pom.xml
```

## Licenza

MIT
