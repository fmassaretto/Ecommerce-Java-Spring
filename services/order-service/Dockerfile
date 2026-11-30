# Stage 1: Build the application JAR
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app

# Copy pom.xml first to cache Maven dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and package the JAR (skipping tests for faster container builds)
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Create a lightweight runtime image
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app

# Copy only the compiled JAR from the build stage
COPY --from=build /app/target/*.jar app.jar

# Spring Boot defaults to port 8080
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
