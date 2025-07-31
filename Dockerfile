# Stage 1: Build với Maven và JDK 21
FROM eclipse-temurin:21-jdk-alpine AS builder

WORKDIR /app

# Copy file pom.xml và tải dependencies trước (tăng tốc build cache)
COPY pom.xml .
RUN mkdir src && echo " " > src/placeholder.txt  # Tạo folder src tạm nếu cần

RUN mvn dependency:go-offline

# Copy toàn bộ source code vào
COPY . .

# Build project, bỏ qua test
RUN mvn clean package -DskipTests

# Stage 2: Chạy app với JDK 21 runtime
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy file jar từ stage build
COPY --from=builder /app/target/*.jar app.jar

# Port ứng dụng của bạn (nếu có)
EXPOSE 8080

# Command để chạy app
ENTRYPOINT ["java", "-jar", "app.jar"]
