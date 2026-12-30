FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY streamforge-events streamforge-events
COPY api-gateway api-gateway
COPY ingestion-service/pom.xml ingestion-service/pom.xml
COPY indexing-service/pom.xml indexing-service/pom.xml
COPY search-api-service/pom.xml search-api-service/pom.xml
RUN mvn -pl api-gateway -am -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/api-gateway/target/api-gateway-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
