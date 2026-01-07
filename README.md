# CI Spring Boot – UDLA

Proyecto demo para la asignatura **Diseño y Arquitectura de Software**.

## Tecnologías

- Java 17
- Spring Boot 4.0.1
- Maven
- Docker
- GitHub Actions

## Endpoint

- `GET /hello` → `Hola UDLA CI/CD`

## CI (Integración continua)

En cada **push a la rama `main`**, GitHub Actions ejecuta:

1. `mvn clean verify`  
   - Compila el proyecto.
   - Ejecuta tests unitarios e integración.

2. `docker build -t myapp:latest .`  
   - Construye una imagen Docker basada en `eclipse-temurin:17-jdk-alpine`.
   - Empaqueta el jar `myapp-0.0.1-SNAPSHOT.jar`.

El workflow se encuentra en `.github/workflows/ci-springboot.yml`.
