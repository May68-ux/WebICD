# Stage 1: Build với Maven + JDK 21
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

# Copy file jar từ stage build
COPY --from=builder /app/target/*.jar app.jar

# Tạo thư mục upload nếu app cần
RUN mkdir -p /app/upload

# Expose port mặc định, chỉ để document, Render sẽ dùng PORT env var
EXPOSE 8080

# ENTRYPOINT chạy app và bind port lấy từ biến môi trường PORT (mặc định 8080 nếu PORT không set)
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT:-8080} --server.address=0.0.0.0"]
