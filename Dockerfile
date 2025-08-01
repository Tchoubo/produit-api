# ----- Étape 1 : Construction du projet avec Maven (Java 21) -----
FROM maven:3.9.11-amazoncorretto-21 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# ----- Étape 2 : Création de l'image finale pour l'exécution (Java 21) -----
FROM amazoncorretto:21-alpine-jdk
WORKDIR /app
COPY --from=build /app/target/produit.jar ./produit.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "produit.jar"]