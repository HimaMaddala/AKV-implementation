# Use an OpenJDK 22 runtime image
FROM openjdk:22-jdk-slim

WORKDIR /app

# Copy jar file (built using mvn package)
COPY target/*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]