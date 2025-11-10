FROM eclipse-temurin:23-jdk AS build
RUN apt-get update && apt-get install -y iputils-ping maven
COPY . /build
WORKDIR /build
#RUN mvn clean package -Dspring.profiles.active=test
RUN mvn clean package -DskipTests

FROM eclipse-temurin:23-jdk
WORKDIR /app
COPY --from=build /build/target/MainBackend-0.0.1-SNAPSHOT.jar ./target/MainBackend-0.0.1-SNAPSHOT.jar
EXPOSE 8443
ENTRYPOINT ["java", "-jar", "target/MainBackend-0.0.1-SNAPSHOT.jar"]