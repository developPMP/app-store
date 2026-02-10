# Documentación - Diagramas de Secuencia

Esta carpeta contiene los diagramas de secuencia del proyecto app-store.

## Archivos Disponibles

### 1. crear-producto-secuencia.mdj
**Formato:** StarUML (.mdj)  
**Descripción:** Diagrama de secuencia completo para la creación de productos  
**Herramienta:** StarUML

#### Cómo abrir:
1. Descarga e instala [StarUML](https://staruml.io/)
2. Abre StarUML
3. Ve a `File > Open...`
4. Selecciona el archivo `crear-producto-secuencia.mdj`

#### Contenido del diagrama:
- **Cliente HTTP**: Origen de la petición POST
- **Security Filter (JWT)**: Validación de autenticación y autorización
- **ProductoResource**: Adaptador de entrada (REST Controller)
- **ProductoService**: Servicio de dominio con lógica de negocio
- **ProductoRepository**: Puerto de salida (interfaz de persistencia)
- **PostgreSQL (Docker)**: Base de datos PostgreSQL en contenedor Docker

#### Flujo representado:
1. Autenticación JWT
2. Validación de datos de entrada
3. Generación de código único (P01, P02, ...)
4. Verificación de duplicados
5. Creación de entidad de dominio
6. Persistencia en PostgreSQL (Docker)
7. Mapeo a DTO de respuesta
8. Respuesta HTTP 201 Created

### 2. crear-producto-secuencia.md
**Formato:** Markdown con Mermaid  
**Descripción:** Documentación completa con diagrama de secuencia en formato Mermaid  
**Herramienta:** Cualquier visor de Markdown (GitHub, IntelliJ IDEA, VS Code)

#### Cómo visualizar:
- **GitHub**: Simplemente abre el archivo en GitHub
- **IntelliJ IDEA**: Abre el archivo y verás el preview automáticamente
- **VS Code**: Instala la extensión "Markdown Preview Mermaid Support"
- **Online**: Usa [Mermaid Live Editor](https://mermaid.live/)

#### Contenido adicional:
- Diagrama de secuencia con numeración automática
- Descripción detallada de cada fase
- Diagrama de arquitectura hexagonal
- Ejemplos de respuestas de error (400, 401, 409)
- Ejemplo de uso con curl
- Explicación de transaccionalidad

## Arquitectura Implementada

El proyecto sigue una **Arquitectura Hexagonal (Ports & Adapters)**:

```
┌─────────────────────────────────────────────────────────┐
│                    Capa de Adaptadores                  │
│  ┌──────────────────┐              ┌─────────────────┐  │
│  │ ProductoResource │              │ RepositoryImpl  │  │
│  │  (Adapter In)    │              │ (Adapter Out)   │  │
│  └──────────────────┘              └─────────────────┘  │
└─────────────┬───────────────────────────────┬───────────┘
              │                               │
       implements                      implements
              │                               │
┌─────────────▼───────────────────────────────▼───────────┐
│                      Capa de Dominio                     │
│  ┌──────────────────┐              ┌─────────────────┐  │
│  │CrearProductoUseCase│            │ProductoRepository│ │
│  │    (Port In)     │              │   (Port Out)    │  │
│  └──────────────────┘              └─────────────────┘  │
│              ▲                               ▲           │
│              │                               │           │
│              └───────┐       ┌───────────────┘           │
│                      │       │                           │
│              ┌───────┴───────┴────┐                      │
│              │  ProductoService   │                      │
│              │     (Domain)       │                      │
│              └────────────────────┘                      │
└──────────────────────────────────────────────────────────┘
```

## Tecnologías

- **Framework**: Quarkus (Jakarta EE)
- **Base de Datos**: PostgreSQL 16 (Docker)
- **API Design**: OpenAPI 3.0 (Contract-First)
- **Arquitectura**: Hexagonal (Ports & Adapters)
- **Seguridad**: JWT Authentication
- **Transacciones**: JTA (@Transactional)

## Endpoints Documentados

- ✅ **POST /api/productos** - Crear producto (diagrama disponible)
- 📋 **GET /api/productos** - Listar productos (pendiente)
- 📋 **GET /api/productos/{codigo}** - Obtener producto (pendiente)
- 📋 **PUT /api/productos/{codigo}** - Actualizar producto (pendiente)
- 📋 **DELETE /api/productos/{codigo}** - Eliminar producto (pendiente)

## Próximos Diagramas

Se recomienda crear diagramas para:
1. Flujo de consulta de productos (GET)
2. Flujo de actualización (PUT)
3. Flujo de eliminación (DELETE)
4. Flujo de búsqueda con paginación
5. Manejo de excepciones (GlobalExceptionHandler)

## Referencias

- **OpenAPI Spec**: `/openapi/api-spec.yaml`
- **Código Fuente**: `/src/main/java/com/miapp/`
- **Tests**: `/src/test/java/com/miapp/`

## Contribuir

Para añadir nuevos diagramas:
1. Crea el archivo `.mdj` en StarUML
2. Exporta también una versión en Mermaid (formato .md)
3. Documenta el flujo con ejemplos y casos de error
4. Actualiza este README con el nuevo diagrama

