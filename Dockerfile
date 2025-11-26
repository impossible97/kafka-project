# Используем стабильный образ Temurin для JDK 17
FROM eclipse-temurin:17-jdk

# Рабочая директория
WORKDIR /app

# Копируем собранный JAR
COPY target/fraud-detection-*.jar app.jar

# Открываем порт приложения
EXPOSE 8080

# Запуск приложения
ENTRYPOINT ["java", "-jar", "app.jar"]
