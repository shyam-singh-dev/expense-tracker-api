# ========== Base Image ==========
FROM eclipse-temurin:21-jre-alpine

# ========== Working Directory ==========
WORKDIR /app

# ========== Copy JAR File ==========
COPY target/expense-tracker-0.0.1-SNAPSHOT.jar app.jar

# ========== Expose Port ==========
EXPOSE 8080

# ========== Run with Docker Profile ==========
ENTRYPOINT ["java", "-jar", "-Dspring.profiles.active=docker", "app.jar"]