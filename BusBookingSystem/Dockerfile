# Use Java 17 as the base image
FROM eclipse-temurin:17-jdk-alpine

# Set the working directory
WORKDIR /app

# Copy the entire repository into the container
COPY . .

# Move into the subfolder
WORKDIR /app/BusBookingSystem

# Give execute permission to mvnw
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline

# Build the application (skip tests for faster deployment)
RUN ./mvnw clean package -DskipTests

# Run the application
ENTRYPOINT ["java", "-jar", "target/*.jar"]