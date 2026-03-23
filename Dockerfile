# === Этап 1: Сборка приложения ===
FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

# Копируем pom.xml и скачиваем зависимости (кеширование слоя)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Копируем исходный код и собираем проект
COPY src ./src
RUN mvn clean package -DskipTests -B

# === Этап 2: Рантайм образ ===
FROM eclipse-temurin:21-jre-alpine

# Метаданные (опционально)
LABEL maintainer="mtipu"
LABEL description="Spring Boot App with PostgreSQL"

# Создаём пользователя для безопасности (не root)
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

WORKDIR /app

# Копируем собранный JAR из builder-этапа
COPY --from=builder --chown=spring:spring /app/target/*.jar app.jar

# Порт приложения
EXPOSE 8080

# Health check (опционально)
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
  CMD wget --no-verbose --tries=1 --spider http://localhost:8080/actuator/health || exit 1

# Запуск приложения
# ⚠️ Важно: переопределяем database URL для Docker
ENTRYPOINT ["java", \
  "-Dspring.datasource.url=jdbc:postgresql://postgres:5432/secondtask", \
  "-Dspring.sql.init.mode=always", \
  "-jar", "app.jar"]