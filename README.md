# Gestión de Activos API

Proyecto Contract First desarrollado con Spring Boot, OpenAPI Generator y Maven.

## Descripción

API REST para la gestión de:

- Activos
- Vulnerabilidades

El proyecto sigue el enfoque Contract First, donde el contrato OpenAPI (`openapi.yaml`) es la fuente de verdad y el código se genera automáticamente a partir de él.

## Tecnologías utilizadas

- Java 17+
- Spring Boot 3.x
- Maven
- OpenAPI Generator
- Spring Security
- Spring Validation
- SpringDoc (Swagger UI)

## Estructura del Proyecto

```
api/
 ├── src/
 │    ├── main/
 │    │    ├── java/
 │    │    └── resources/
 │    │         └── openapi/openapi.yaml
 ├── pom.xml
 ├── mvnw
 ├── mvnw.cmd
 └── .gitignore
```

El código generado automáticamente se encuentra en:

```
target/generated-sources/openapi
```

Este directorio no se sube al repositorio.

## Cómo compilar el proyecto

Desde la raíz del proyecto ejecutar:

```bash
mvn clean compile
```

Este comando:

- Limpia el proyecto
- Genera el código automáticamente desde `openapi.yaml`
- Compila la aplicación

## Cómo ejecutar la aplicación

Ejecutar:

```bash
mvn spring-boot:run
```

La aplicación iniciará en:

```
http://localhost:8080
```

## Base URL de la API

```
http://localhost:8080/api/v1
```

## Endpoints principales

### Activos

- GET /activos
- POST /activos
- GET /activos/{id}
- DELETE /activos/{id}

### Vulnerabilidades

- GET /vulnerabilidades
- POST /vulnerabilidades

## Swagger UI

Una vez ejecutada la aplicación:

```
http://localhost:8080/swagger-ui/index.html
```

Documentación OpenAPI en formato JSON:

```
http://localhost:8080/v3/api-docs
```

## Generación de Código (Contract First)

El código se genera automáticamente desde:

```
src/main/resources/openapi/openapi.yaml
```

Mediante el plugin:

```
openapi-generator-maven-plugin
```

Para regenerar el código manualmente:

```bash
mvn generate-sources
```

## Requisitos

- Java 17 o superior
- Maven 3.9 o superior

Verificar versiones:

```bash
java -version
mvn -version
```
