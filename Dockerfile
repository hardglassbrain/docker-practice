# Stage 1: Build the application
# Use a Maven/JDK base image for the build process
FROM eclipse-temurin:17-jdk-jammy AS build

# Set the working directory inside the container
WORKDIR /app

# Copy the Maven wrapper files and pom.xml to download dependencies
COPY .mvn .mvn
COPY mvnw pom.xml ./

# Copy the project source code
COPY src ./src

# Build the application using the Maven wrapper.
# The `clean package` command builds the JAR file.
# The `-DskipTests` flag skips running tests to speed up the build.
RUN ./mvnw clean package -DskipTests

# Stage 2: Create the final, lean image
# Use a JRE (Java Runtime Environment) base image, which is smaller than a JDK.
FROM eclipse-temurin:17-jre-jammy

# Set the working directory for the final application
WORKDIR /app

# Expose port 8080, which the Spring Boot application runs on
EXPOSE 8080

# Copy the built JAR file from the `build` stage to the final image
COPY --from=build /app/target/*.jar app.jar

# Set the command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]