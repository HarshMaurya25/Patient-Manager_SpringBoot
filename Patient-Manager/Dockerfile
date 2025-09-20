# Stage 1: Build
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Copy pom.xml and download dependencies (for caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the project (skip tests for speed)
RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM openjdk:21-jdk-slim AS runner

WORKDIR /app

# Copy the JAR from builder stage (check your JAR name)
# Copy the JAR from builder stage
COPY --from=builder /app/target/app.jar app.jar



# Expose Spring Boot port
EXPOSE 4000

# Run the JAR
ENTRYPOINT ["java", "-jar", "app.jar"]
