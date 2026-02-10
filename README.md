# 🏪 App Store - Backend API

> API REST con **Arquitectura Hexagonal**, **Contract-First** usando **Quarkus + Java 21 + PostgreSQL**

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.org/)
[![Quarkus](https://img.shields.io/badge/Quarkus-3.17.5-blue.svg)](https://quarkus.io/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue.svg)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Ready-brightgreen.svg)](https://www.docker.com/)

---

## 🚀 Inicio Rápido

### 1️⃣ Iniciar PostgreSQL

```bash
docker-compose up -d
```

### 2️⃣ Verificar Base de Datos

```bash
./verificar-postgresql.sh
```

### 3️⃣ Ejecutar la Aplicación

```bash
mvn quarkus:dev
```

### 4️⃣ Acceder a la API

- **Swagger UI**: http://localhost:8080/swagger-ui
- **API Docs**: http://localhost:8080/openapi
- **Health Check**: http://localhost:8080/q/health

---

## 🏗️ Arquitectura

Este proyecto implementa **Arquitectura Hexagonal (Ports & Adapters)**:

```
┌─────────────────────────────────────────────────┐
│            Adaptadores de Entrada               │
│  ┌──────────────────────────────────────────┐   │
│  │   ProductoResource (REST Controller)    │   │
│  │   - POST   /api/productos                │   │
│  │   - GET    /api/productos                │   │
│  │   - GET    /api/productos/{codigo}       │   │
│  │   - PUT    /api/productos/{codigo}       │   │
│  │   - DELETE /api/productos/{codigo}       │   │
│  └──────────────────────────────────────────┘   │
└───────────────────┬─────────────────────────────┘
                    │ implements
┌───────────────────▼─────────────────────────────┐
│              Puertos de Entrada                 │
│  ┌──────────────────────────────────────────┐   │
│  │  CrearProductoUseCase                    │   │
│  │  ConsultarProductoUseCase                │   │
│  │  ActualizarProductoUseCase               │   │
│  │  EliminarProductoUseCase                 │   │
│  └──────────────────────────────────────────┘   │
└───────────────────┬─────────────────────────────┘
                    │ implemented by
┌───────────────────▼─────────────────────────────┐
│                Capa de Dominio                  │
│  ┌──────────────────────────────────────────┐   │
│  │        ProductoService                   │   │
│  │  - Lógica de negocio                     │   │
│  │  - Validaciones de dominio               │   │
│  │  - Reglas de negocio                     │   │
│  └──────────────────────────────────────────┘   │
└───────────────────┬─────────────────────────────┘
                    │ uses
┌───────────────────▼─────────────────────────────┐
│              Puertos de Salida                  │
│  ┌──────────────────────────────────────────┐   │
│  │  ProductoRepository                      │   │
│  │  PlantillaStorage                        │   │
│  └──────────────────────────────────────────┘   │
└───────────────────┬─────────────────────────────┘
                    │ implemented by
┌───────────────────▼─────────────────────────────┐
│           Adaptadores de Salida                 │
│  ┌──────────────────────────────────────────┐   │
│  │  ProductoPostgreSQLAdapter               │   │
│  │  PlantillaBlobAdapter                    │   │
│  └──────────────────────────────────────────┘   │
└─────────────────────────────────────────────────┘
```

---

## 📚 Tecnologías

| Categoría | Tecnología |
|-----------|------------|
| **Lenguaje** | Java 21 LTS |
| **Framework** | Quarkus 3.17.5 |
| **Base de Datos** | PostgreSQL 16 (Docker) |
| **ORM** | Hibernate ORM with Panache |
| **API Design** | OpenAPI 3.0 (Contract-First) |
| **Seguridad** | JWT (OIDC) |
| **Mapeo** | MapStruct 1.5.5 |
| **Contenedores** | Docker & Docker Compose |
| **Cloud Storage** | Azure Blob Storage |

---

## 📂 Estructura del Proyecto

```
app-store/
├── docker-compose.yml                    # Configuración PostgreSQL
├── verificar-postgresql.sh               # Script de verificación
├── MIGRACION_COMPLETA.md                 # Documentación de migración
│
├── openapi/
│   └── api-spec.yaml                     # Especificación OpenAPI
│
├── docker/
│   ├── init-db.sql                       # Script de inicialización BD
│   └── README.md                         # Documentación Docker
│
├── docs/
│   ├── crear-producto-secuencia.md       # Diagrama Mermaid
│   ├── crear-producto-secuencia.puml     # Diagrama PlantUML
│   ├── crear-producto-secuencia.mdj      # Diagrama StarUML
│   └── README.md                         # Índice de documentación
│
└── src/main/java/com/miapp/
    ├── adapter/
    │   ├── in/rest/                      # Controladores REST
    │   │   ├── ProductoResource.java
    │   │   ├── mapper/                   # DTO Mappers
    │   │   └── exception/                # Exception Handlers
    │   │
    │   └── out/
    │       ├── postgresql/               # Adaptador PostgreSQL
    │       │   ├── ProductoPostgreSQLAdapter.java
    │       │   ├── entity/
    │       │   └── mapper/
    │       ├── blob/                     # Adaptador Azure Blob
    │       └── cosmos/                   # Adaptador Cosmos (MF Config)
    │
    ├── domain/
    │   ├── model/                        # Entidades de dominio
    │   │   ├── Producto.java
    │   │   ├── Page.java
    │   │   └── DatosImpresion.java
    │   │
    │   ├── port/
    │   │   ├── in/                       # Casos de uso (interfaces)
    │   │   │   ├── CrearProductoUseCase.java
    │   │   │   ├── ConsultarProductoUseCase.java
    │   │   │   ├── ActualizarProductoUseCase.java
    │   │   │   └── EliminarProductoUseCase.java
    │   │   │
    │   │   └── out/                      # Repositorios (interfaces)
    │   │       ├── ProductoRepository.java
    │   │       └── PlantillaStorage.java
    │   │
    │   ├── service/                      # Servicios de dominio
    │   │   └── ProductoService.java
    │   │
    │   └── exception/                    # Excepciones de dominio
    │       ├── ProductoNoEncontradoException.java
    │       └── ProductoYaExisteException.java
    │
    └── config/                           # Configuración
        └── CosmosClientProducer.java
```

---

## 🔧 Configuración

### Variables de Entorno

```bash
# Base de Datos
DB_USER=app_user
DB_PASSWORD=app_pass

# Azure (Opcional)
AZURE_TENANT_ID=your-tenant-id
AZURE_CLIENT_ID=your-client-id
AZURE_COSMOS_ENDPOINT=your-cosmos-endpoint
AZURE_COSMOS_KEY=your-cosmos-key
AZURE_STORAGE_CONNECTION_STRING=your-storage-connection

# CORS
CORS_ORIGINS=http://localhost:4200
```

### Perfiles

- **dev**: Desarrollo local con PostgreSQL en Docker
- **test**: Tests con H2 in-memory
- **prod**: Producción (configurar variables de entorno)

---

## 🧪 Testing

```bash
# Ejecutar tests
mvn test

# Tests en modo continuo
mvn quarkus:test

# Cobertura de código
mvn clean verify
```

---

## 📊 Base de Datos

### Esquema

```sql
-- Tabla productos
CREATE TABLE productos (
    codigo VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(500)
);

-- Secuencia para generar códigos
CREATE SEQUENCE seq_producto START WITH 1;

-- Índices
CREATE INDEX idx_productos_nombre ON productos (nombre);
CREATE INDEX idx_productos_nombre_upper ON productos (UPPER(nombre));
```

### Comandos Útiles

```bash
# Conectar a la base de datos
docker exec -it app-store-postgres psql -U app_user -d app_store

# Backup
docker exec app-store-postgres pg_dump -U app_user app_store > backup.sql

# Restore
docker exec -i app-store-postgres psql -U app_user app_store < backup.sql

# Ver logs
docker-compose logs -f postgres
```

---

## 📡 API Endpoints

### Productos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/api/productos` | Crear producto |
| `GET` | `/api/productos` | Listar productos (paginado) |
| `GET` | `/api/productos/{codigo}` | Obtener producto por código |
| `PUT` | `/api/productos/{codigo}` | Actualizar producto |
| `DELETE` | `/api/productos/{codigo}` | Eliminar producto |

### Otros

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/impresion/{tipo}/{id}` | Obtener datos para impresión |
| `GET` | `/api/mf-config` | Obtener configuración MF |

---

## 🔐 Seguridad

- **Autenticación**: JWT (OIDC con Microsoft Entra ID)
- **Autorización**: Role-based (`@RolesAllowed`)
- **CORS**: Configurado para desarrollo

---

## 📖 Documentación

- **[Diagrama de Secuencia](docs/crear-producto-secuencia.md)**: Flujo completo de creación de productos
- **[Guía de Docker](docker/README.md)**: Comandos y troubleshooting
- **[Migración PostgreSQL](MIGRACION_COMPLETA.md)**: Detalles de la migración desde Oracle
- **[OpenAPI Spec](openapi/api-spec.yaml)**: Especificación de la API

---

## 🐳 Docker

```bash
# Iniciar servicios
docker-compose up -d

# Ver estado
docker-compose ps

# Logs
docker-compose logs -f

# Detener
docker-compose down

# Limpiar todo (¡cuidado! elimina datos)
docker-compose down -v
```

---

## 🚧 Roadmap

- [ ] Implementar cache con Redis
- [ ] Añadir métricas con Prometheus
- [ ] Configurar CI/CD
- [ ] Implementar migraciones con Flyway
- [ ] Añadir tests de integración
- [ ] Documentar más casos de uso

---

## 🤝 Contribuir

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/amazing-feature`)
3. Commit tus cambios (`git commit -m 'Add amazing feature'`)
4. Push a la rama (`git push origin feature/amazing-feature`)
5. Abre un Pull Request

---

## 📝 Licencia

Este proyecto es privado y confidencial.

---

## 👥 Equipo

Desarrollado con ❤️ por el equipo de desarrollo.

---

## 📞 Soporte

- **Documentación**: Ver carpeta `/docs`
- **Issues**: Reportar en el sistema de tickets
- **Email**: soporte@miempresa.com

---

**Última actualización**: 9 de febrero de 2026

