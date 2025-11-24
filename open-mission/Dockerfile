FROM eclipse-temurin:21 AS builder

WORKDIR /app

COPY build.gradle.kts ./
COPY settings.gradle.kts ./
COPY src /app/src
COPY gradlew .
COPY gradle/ ./gradle/

RUN ./gradlew build

RUN  find build/libs/ -name "*.jar" -exec mv {} app.jar \;

FROM eclipse-temurin:21

WORKDIR /app

COPY --from=builder /app/app.jar .
COPY externals/java-racingcar-8 /app/externals/java
COPY externals/kotlin-racing-car /app/externals/kotlin

ENTRYPOINT ["java", "-jar", "app.jar"]