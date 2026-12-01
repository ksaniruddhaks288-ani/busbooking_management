# Use Java 17 with Maven as the base image
FROM maven:3.9-eclipse-temurin-17-alpine

# Set working directory
WORKDIR /app

# Copy the entire project
COPY . .

# Move into the project folder
WORKDIR /app/BusBookingSystem

# Build the application
RUN mvn clean package -DskipTests

# Run the application (Auto-find the JAR file)
ENTRYPOINT ["sh", "-c", "java -jar $(find /app -name '*.jar' | head -n 1)"]