# Etapa 1: Compilación
FROM maven:3.6.3-jdk-8 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución
FROM amazoncorretto:8-al2-full
WORKDIR /app
COPY --from=build /app/target/spg-agroecologia-0.0.1.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]