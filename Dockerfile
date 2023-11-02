FROM openjdk:8-jre-alpine
ADD target/spg-agroecologia-0.0.1.jar spg-agroecologia.jar
ENTRYPOINT ["java", "-jar", "spg-agroecologia.jar"]