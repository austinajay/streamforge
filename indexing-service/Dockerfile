FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY streamforge-events streamforge-events
COPY indexing-service indexing-service
COPY ingestion-service/pom.xml ingestion-service/pom.xml
COPY search-api-service/pom.xml search-api-service/pom.xml
COPY api-gateway/pom.xml api-gateway/pom.xml
RUN mvn -pl indexing-service -am -DskipTests package

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/indexing-service/target/indexing-service-1.0.0.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
