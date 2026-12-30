FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY streamforge-events streamforge-events
COPY search-api-service search-api-service
COPY ingestion-service/pom.xml ingestion-service/pom.xml
COPY indexing-service/pom.xml indexing-service/pom.xml
COPY api-gateway/pom.xml api-gateway/pom.xml
RUN mvn -pl search-api-service -am -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/search-api-service/target/search-api-service-1.0.0.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
