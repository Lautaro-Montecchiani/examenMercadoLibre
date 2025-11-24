# Mutant Detector API

API REST para detectar si un humano es mutante basándose en su secuencia de ADN. Proyecto desarrollado para el examen técnico de Mercado Libre.

## 🚀 Tecnologías
- Java 17
- Spring Boot 3
- H2 Database (In-Memory)
- Docker
- JUnit 5 & Mockito
- Swagger / OpenAPI

## 📋 Requisitos Cumplidos
- **Nivel 1**: Algoritmo de detección eficiente (O(N)).
- **Nivel 2**: API REST hosteada (preparada para Render).
- **Nivel 3**: Base de datos H2, Estadísticas y Diagramas.

## 🛠️ Ejecución

### Opción 1: Local con Gradle
```bash
./gradlew bootRun
```
La API estará disponible en `http://localhost:8080`.

### Opción 2: Docker
```bash
# Construir imagen
docker build -t mutant-api .

# Ejecutar contenedor
docker run -p 8080:8080 mutant-api
```

## 📚 Documentación API
Una vez iniciada la aplicación, accede a la documentación interactiva:
- **Swagger UI**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

### Endpoints
- `POST /mutant`: Detecta si un ADN es mutante.
- `GET /stats`: Devuelve estadísticas de las verificaciones.

## 🧪 Testing
Ejecutar suite de tests y reporte de cobertura:
```bash
./gradlew test jacocoTestReport
```
El reporte de cobertura estará en `build/reports/jacoco/test/html/index.html`.

## 📊 Diagramas
Ver [diagramas.md](diagramas.md) para los diagramas de secuencia del flujo de detección y estadísticas.
