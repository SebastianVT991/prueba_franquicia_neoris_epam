FROM eclipse-temurin:17-jdk as build

COPY . /app
WORKDIR /app

RUN chmod +x mvnw
RUN ./mvnw package -DskipTests
RUN mv -f target/*.jar franquicias.jar

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/franquicias.jar franquicias.jar

RUN useradd runtime
USER runtime

ENTRYPOINT [ "java", "-jar", "franquicias.jar" ]