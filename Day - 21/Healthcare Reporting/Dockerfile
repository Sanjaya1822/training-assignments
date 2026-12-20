# Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package

# Runtime stage
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system appuser
COPY --from=build /app/target/healthcare-reporting-1.0.jar app.jar
USER appuser
CMD ["java", "-jar", "app.jar"]
