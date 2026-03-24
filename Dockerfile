# ── Stage 1: Build ──────────────────────────────────────────────────────────
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Cache Maven dependencies separately from source code
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN ./mvnw -q dependency:go-offline

# Copy source and build the jar
COPY src ./src
RUN ./mvnw -q package -DskipTests

# ── Stage 2: Runtime (JRE only, ~200 MB smaller) ────────────────────────────
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/WebCangICD-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

# -Xms / -Xmx: tune to your VPS plan RAM (adjust if needed)
# -Djava.security.egd: faster startup on Linux by using /dev/urandom
ENTRYPOINT ["java", \
  "-Xms256m", "-Xmx512m", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-jar", "app.jar"]