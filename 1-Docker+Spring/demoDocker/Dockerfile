# Step 1: Use a lightweight Java 17 runtime as the base image
FROM openjdk:26-jdk

# Step 2: Set a working directory inside the container
WORKDIR /app

# Step 3: Copy your built JAR file from the target folder into the container
# Replace 'rest-doccer-demo.jar' with your actual JAR name from target/
COPY demoDocker/target/rest-doccer-demo.jar app.jar

# Step 4: Expose the default Spring Boot port
EXPOSE 8080

# Step 5: Command to run the application
CMD ["java", "-jar", "app.jar"]

#on terminal to build: docker build -t demo_rest_docker:v1 .
#on terminal to run: docker run -p 8080:8080 demo_rest_docker.jar