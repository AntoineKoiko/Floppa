FROM maven:3.9-amazoncorretto-11

WORKDIR /app

COPY pom.xml .
COPY src ./src

CMD ["mvn", "compile", "exec:java", "-P", "no-pretty", "-e", "-X"]