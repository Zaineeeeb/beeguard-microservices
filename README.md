# BeeGuard - Plateforme Microservices de Surveillance des Ruches

Application développée avec **Spring Boot 4.2.0** et **Spring Cloud 2026.0.0**.

## Architecture
- `discovery-service` (8761) : Serveur Eureka
- `config-service` (8888) : Serveur de configuration centralisée
- `gateway-service` (8080) : API Gateway avec routage dynamique
- `auth-service` (8084) : Authentification et génération de tokens JWT
- `ruche-service` (8081) : Gestion des ruchers et des ruches (MySQL + Flyway + DTO)
- `controle-service` (8082) : Contrôles sanitaires (OpenFeign synchrone + Producteur RabbitMQ)
- `alerte-service` (8083) : Alertes et notifications email (Consommateur RabbitMQ + MySQL + Mailpit)

## Lancement
1. Démarrer RabbitMQ et Mailpit avec Docker :
   ```bash
   docker compose up -d