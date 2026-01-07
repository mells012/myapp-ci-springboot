FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Este nombre coincide con el jar que viste en la consola: myapp-0.0.1-SNAPSHOT.jar
COPY target/myapp-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app.jar"]
