#FROM ubuntu:latest
#LABEL authors="Diego Arias"
#
#ENTRYPOINT ["top", "-b"]

# Etapa 1: Build con Gradle 8.14.2 y JDK 21 (compilación)
#La versión de Graddle está en la carpeta graddle/wrapper/graddle-wrapper.properties (no la .graddle).
FROM gradle:8.14.3-jdk21 AS build
COPY --chown=gradle:gradle . /app
WORKDIR /app
RUN gradle bootJar --no-daemon

# Etapa 2: Runtime con JDK 21 (ejecución), JDK que se usa en el proyecto
FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY --from=build /app/build/libs/*.jar recommender.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "recommender.jar"]