# Use Java 17 as the base image
FROM eclipse-temurin:17-jdk-alpine

# Set the working directory
WORKDIR /app

# Copy the Maven wrapper and pom.xml from the subfolder
COPY BusBookingSystem/.mvn/ .mvn
COPY BusBookingSystem/mvnw BusBookingSystem/pom.xml ./

# Give execute permission to mvnw
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw dependency:go-offline

# Copy the source code from the subfolder
COPY BusBookingSystem/src ./src

# Build the application
RUN ./mvnw clean package -DskipTests

# Run the application
ENTRYPOINT ["java", "-jar", "target/*.jar"]