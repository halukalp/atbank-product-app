# 1. Asama: Gradle ile Derleme (Java 8)
# Projede gradlew bulunmadigi icin dogrudan Gradle + JDK 8 imaji kullanilir.
FROM gradle:7.6-jdk8 AS build
WORKDIR /app

COPY build.gradle settings.gradle ./
COPY src ./src

# Plain JAR uretilmesini onlemek ve yalnizca calistirilabilir Spring Boot JAR'ini almak icin bootJar kullanilir.
RUN gradle bootJar --no-daemon




# 2. Asama: Calistirma (Hafif JRE 8)
FROM eclipse-temurin:8-jre
WORKDIR /app

COPY --from=build /app/build/libs/*.jar app.jar

ENV SPRING_PROFILES_ACTIVE=production-docker
ENV SERVER_PORT=7050
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75.0"

EXPOSE 7050

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Dspring.profiles.active=${SPRING_PROFILES_ACTIVE} -Dserver.port=${SERVER_PORT} -jar /app/app.jar"]
