FROM openjdk:8-jre-alpine
COPY target/spg-agroecologia.jar /app/spg-agroecologia.jar
WORKDIR /app
EXPOSE 8080
CMD ["java", "-jar", "spg-agroecologia.jar"]