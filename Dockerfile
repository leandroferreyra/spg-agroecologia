FROM openjdk:8-jre-alpine
COPY target/spg-agroecologia-0.0.1.jar /app/spg-agroecologia.jar
WORKDIR /app
EXPOSE 8080
CMD ["java", "-jar", "spg-agroecologia.jar"]