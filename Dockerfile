# Image de base avec JDK 17
FROM eclipse-temurin:17-jre-alpine

# Répertoire de travail
WORKDIR /app

# Copier le JAR construit par Maven
COPY target/*.jar app.jar

# Port exposé
EXPOSE 8081

# Commande de démarrage
ENTRYPOINT ["java", "-jar", "app.jar"]