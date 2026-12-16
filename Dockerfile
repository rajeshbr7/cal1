
# Stage 1: Build Java application
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package

# Stage 2: Run Java application
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/calculator-0.0.1-SNAPSHOT.jar app.jar

CMD ["java", "-cp", "app.jar", "com.example.App"]
