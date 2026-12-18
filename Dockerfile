
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY target/PalindromeChecker-1.0-SNAPSHOT.jar app.jar

CMD ["java", "-cp", "app.jar", "com.example.main"]
