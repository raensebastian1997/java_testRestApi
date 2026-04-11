# Stage 1: Build using Maven with Amazon Corretto
FROM maven:3.9-amazoncorretto-17 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Runtime using Amazon Corretto
FROM amazoncorretto:17
WORKDIR /app
COPY --from=builder /app/target/warehouse-management-*.jar app.jar

ENTRYPOINT ["java","-jar","app.jar"]
