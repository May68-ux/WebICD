# Stage 1: Build jar
FROM eclipse-temurin:21-jdk-alpine as builder

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package

# Stage 2: Run jar
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/WebCangICD-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
