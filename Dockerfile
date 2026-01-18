FROM gradle:jdk21 AS build
WORKDIR /app
COPY gradle/ gradle/
COPY build.gradle.kts settings.gradle.kts gradlew ./
RUN ./gradlew dependencies --no-daemon
COPY . .
RUN ./gradlew assemble --no-daemon

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080/tcp
ENTRYPOINT ["java", "-jar", "app.jar"]
