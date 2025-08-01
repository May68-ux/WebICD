# Stage 1: Build với Maven chính thức có JDK 21
FROM maven:3.9.4-eclipse-temurin-21-alpine AS builder

WORKDIR /app

# Copy pom.xml và tải dependencies (cache build nhanh hơn)
COPY pom.xml .
RUN mkdir src && echo " " > src/placeholder.txt

RUN mvn dependency:go-offline

# Copy toàn bộ source code
COPY . .

# Build project, bỏ qua test
RUN mvn clean package -DskipTests

# Stage 2: Chạy app với JDK 21 runtime
FROM eclipse-temurin:21-jre

WORKDIR /app

# Tạo thư mục upload trước khi chạy app
RUN mkdir -p /app/upload && chmod 755 /app/upload

# Copy file jar từ stage build
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENV PORT=10000
ENTRYPOINT ["java", "-jar", "app.jar", "--server.port=${PORT}"]
