# Etapa 1: Compilación
FROM maven:3.6.3-jdk-8 AS build
WORKDIR /app
# Primero solo el pom para cachear dependencias entre builds
COPY pom.xml .
RUN mvn -q dependency:go-offline || true
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución
FROM amazoncorretto:8-al2-full
WORKDIR /app
COPY --from=build /app/target/spg-agroecologia-0.0.1.jar app.jar
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=5s --start-period=40s --retries=5 \
  CMD curl -f http://localhost:8080/tesina/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "app.jar"]
