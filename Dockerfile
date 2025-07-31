# Stage 1: Build jar
FROM maven:3.9.1-eclipse-temurin-21 as builder

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 2: Run jar
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/WebCangICD-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
