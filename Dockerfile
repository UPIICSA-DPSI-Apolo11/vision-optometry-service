# syntax=docker/dockerfile:1.7

FROM maven:3.9.8-eclipse-temurin-17 AS build
WORKDIR /app

# Copy first to leverage Docker layer caching for dependencies.
COPY pom.xml .
RUN mvn -q -DskipTests dependency:go-offline

COPY src ./src
RUN mvn -q -DskipTests clean package

FROM eclipse-temurin:17-jre-jammy AS runtime
WORKDIR /app

# Spring Boot default HTTP port.
EXPOSE 8086

# Optional JVM tuning for containers.
ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0 -XX:+UseContainerSupport"

COPY --from=build /app/target/*.jar /app/app.jar
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
