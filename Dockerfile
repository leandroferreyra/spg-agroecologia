FROM amazoncorretto:8-al2-full
ADD target/spg-agroecologia-0.0.1.jar spg-agroecologia.jar
ENTRYPOINT ["java", "-jar", "spg-agroecologia.jar"]