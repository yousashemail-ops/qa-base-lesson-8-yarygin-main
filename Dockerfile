FROM maven:3.9-eclipse-temurin-21

WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -q

COPY src ./src
ENTRYPOINT ["mvn", "test"]