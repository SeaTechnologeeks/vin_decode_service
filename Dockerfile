# Use the official maven/Java 11 image to create a build artifact
FROM maven:3.8.4-openjdk-17  AS build



# Copy the source code
COPY pom.xml /build/
COPY src /build/src/

# Set the working directory
WORKDIR /build/

# Build the application
RUN mvn -B -DskipTests clean package

# Use AdoptOpenJDK as a base image
FROM  openjdk:17-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the JAR file from the build stage to the current directory
COPY --from=build /build/target/*.jar /app/app.jar

# Expose the port that your Spring Boot application listens on
EXPOSE 8080

# Set the command to run your application
CMD ["java", "-jar", "app.jar"]
