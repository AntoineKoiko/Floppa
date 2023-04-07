
# Build stage
FROM maven:3.9-amazoncorretto-11 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn package -B -P no-pretty --file pom.xml -Dmaven.test.skip=true

# Run stage
FROM amazoncorretto:11-alpine

WORKDIR /app

COPY --from=build /app/target/jersey-api-0.0.1-jar-with-dependencies.jar ./floppa.jar

CMD ["java", "-jar", "floppa.jar"]