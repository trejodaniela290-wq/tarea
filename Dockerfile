# Etapa 1: compilar
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
COPY data ./data
RUN mvn clean package -DskipTests

# Etapa 2: correr
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/cv-api-1.0.0.jar app.jar
COPY --from=build /app/data ./data
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]