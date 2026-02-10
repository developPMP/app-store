# App Store - Backend Hexagonal

Backend API con **Arquitectura Hexagonal** (Ports & Adapters) + **Contract First** (OpenAPI) usando **Quarkus 3.17 + Java 21 LTS**.

## 📐 Arquitectura

```
                    ADAPTER IN (REST)
                           ↓
                    Ports IN (UseCase)
                           ↓
                       DOMAIN
                    (lógica negocio)
                           ↓
                    Ports OUT (interfaces)
                           ↓
                    ADAPTER OUT
                (PostgreSQL, Cosmos, Blob)
```

Ver diagrama completo: [`arquitectura-hexagonal.drawio`](arquitectura-hexagonal.drawio)

## 🚀 Compilar y Ejecutar

### 1. Generar código desde OpenAPI (Contract First)

```bash
mvn compile
```

Esto genera automáticamente:
- `ProductosApi.java` (interface JAX-RS)
- `ImpresionApi.java`
- `MfConfigApi.java`
- DTOs: `ProductoResponse`, `CrearProductoRequest`, etc.

### 2. Modo desarrollo

```bash
mvn quarkus:dev
```

Acceder a:
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui
- OpenAPI JSON: http://localhost:8080/openapi
- Health: http://localhost:8080/q/health

## 📦 Stack Tecnológico

| Componente | Tecnología |
|---|---|
| Framework | Quarkus 3.17 |
| Java | OpenJDK 21 LTS |
| API Contract | OpenAPI 3.0.3 |
| REST | JAX-RS (RESTEasy Reactive) |
| Persistencia | Hibernate ORM + Panache |
| Base de datos | PostgreSQL 16 |
| Mapping | MapStruct 1.5.5 |
| Seguridad | OIDC (Entra ID) |
| Azure | Cosmos DB SDK, Blob Storage SDK |
