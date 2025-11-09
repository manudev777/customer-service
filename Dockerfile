FROM eclipse-temurin:11-jdk-jammy
ARG JAR_FILE=target/customer-service-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} /app/customer-service.jar
EXPOSE 8091
ENTRYPOINT ["java","-jar","/app/customer-service.jar"]
