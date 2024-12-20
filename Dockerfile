# STAGE 1: Build (opzionale se hai già il jar)
# Se hai già il jar compilato, puoi saltare direttamente allo STAGE 2.
# Altrimenti, se vuoi automatizzare, utilizza un’immagine Maven per la build.
FROM maven:3.8.4-amazoncorretto-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# STAGE 2: Runtime
FROM amazoncorretto:17-alpine
WORKDIR /app

# Se hai usato lo STAGE 1, copia direttamente il jar costruito:
COPY --from=builder /app/target/backend-0.0.1-SNAPSHOT.jar app.jar

# Se invece hai già il jar locale (compilato precedentemente), fai:
# COPY target/nomeapp-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]


