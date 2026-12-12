FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw && ./mvnw -q dependency:go-offline
COPY src src
RUN ./mvnw -q -DskipTests package

# Imagem final, só com o necessário para executar
FROM eclipse-temurin:25-jre
WORKDIR /app
RUN useradd --system --no-create-home appuser
COPY --from=build /app/target/api-*.jar app.jar
USER appuser
# A VPS tem 4 GB para API, banco e Caddy
ENV JAVA_TOOL_OPTIONS="-Xmx768m"
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
