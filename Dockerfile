FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /src
COPY app/pom.xml .
COPY app/src src
RUN mvn -B package
FROM eclipse-temurin:17-jre
WORKDIR /opt/clinic
COPY --from=build /src/target/smart-clinic-1.0.0.jar clinic.jar
USER 10001
EXPOSE 8080
ENTRYPOINT ["java","-jar","clinic.jar"]
