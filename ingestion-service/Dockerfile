FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY streamforge-events streamforge-events
COPY ingestion-service ingestion-service
COPY indexing-service/pom.xml indexing-service/pom.xml
COPY search-api-service/pom.xml search-api-service/pom.xml
COPY api-gateway/pom.xml api-gateway/pom.xml
RUN mvn -pl ingestion-service -am -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/ingestion-service/target/ingestion-service-1.0.0.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
