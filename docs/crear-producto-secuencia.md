# Diagrama de Secuencia - Crear Producto

## Flujo Completo del Endpoint POST /api/productos

Este diagrama muestra el flujo de ejecución completo siguiendo la arquitectura hexagonal implementada en el proyecto.

```mermaid
sequenceDiagram
    autonumber
    participant Cliente as Cliente HTTP
    participant Security as Security Filter<br/>(JWT)
    participant Resource as ProductoResource<br/>(Adapter In)
    participant Mapper as ProductoRestMapper
    participant UseCase as CrearProductoUseCase<br/>(Port In)
    participant Service as ProductoService<br/>(Domain)
    participant Repository as ProductoRepository<br/>(Port Out)
    participant DB as PostgreSQL<br/>(Docker)

    Cliente->>Security: POST /api/productos<br/>Authorization: Bearer {token}
    Note over Cliente,Security: CrearProductoRequest<br/>{nombre, descripcion}
    
    Security->>Security: Validar JWT Token
    Security->>Security: Verificar roles (@RolesAllowed)
    
    alt Token inválido o expirado
        Security-->>Cliente: 401 Unauthorized<br/>ErrorResponse
    else Token válido
        Security->>Resource: crearProducto(request)
        
        Resource->>Resource: Validar @Valid annotations
        
        alt Validación fallida
            Resource-->>Cliente: 400 Bad Request<br/>ErrorResponse
        else Validación exitosa
            Resource->>UseCase: ejecutar(nombre, descripcion)
            Note over Resource,UseCase: Interface segregation<br/>(Port In)
            
            UseCase->>Service: ejecutar(nombre, descripcion)
            
            Service->>Repository: generarCodigo()
            Note over Service,Repository: Port Out (Interface)
            Repository->>DB: SELECT nextval('seq_producto')
            DB-->>Repository: contador
            Repository-->>Service: "P01", "P02", etc.
            
            Service->>Repository: existePorCodigo(codigo)
            Repository->>DB: SELECT WHERE codigo = ?
            DB-->>Repository: exists: boolean
            Repository-->>Service: false
            
            alt Producto ya existe
                Service->>Service: throw ProductoYaExisteException(codigo)
                Service-->>Resource: ProductoYaExisteException
                Resource-->>Cliente: 409 Conflict<br/>ErrorResponse
            else Producto no existe
                Service->>Service: new Producto(codigo, nombre, descripcion)
                Note over Service: Crear entidad de dominio<br/>con validaciones
                
                Service->>Repository: guardar(producto)
                Note over Service,Repository: @Transactional
                Repository->>DB: INSERT INTO productos
                DB-->>Repository: producto persistido
                Repository-->>Service: Producto
                
                Service-->>UseCase: Producto
                UseCase-->>Resource: Producto
                
                Resource->>Mapper: toResponse(producto)
                Note over Mapper: Domain → DTO<br/>ProductoResponse
                Mapper-->>Resource: ProductoResponse
                
                Resource->>Resource: Crear header Location<br/>/api/productos/{codigo}
                Resource-->>Cliente: 201 Created<br/>Location: /api/productos/P01<br/>ProductoResponse
            end
        end
    end
```

## Descripción del Flujo

### 1. Autenticación y Autorización (Pasos 1-5)
- El cliente envía una petición POST con el token JWT en el header `Authorization`
- El filtro de seguridad valida el token y verifica los roles requeridos
- Si el token es inválido, retorna **401 Unauthorized**

### 2. Validación de Entrada (Pasos 6-8)
- El `ProductoResource` recibe el `CrearProductoRequest`
- Se validan las anotaciones `@Valid`:
  - `nombre`: requerido, mínimo 1 carácter, máximo 100
  - `descripcion`: opcional, máximo 500 caracteres
- Si la validación falla, retorna **400 Bad Request**

### 3. Lógica de Dominio (Pasos 9-15)
- El adaptador invoca el caso de uso a través del puerto de entrada
- El servicio de dominio genera un código único (P01, P02, ...)
- Verifica que no exista un producto con el mismo código
- Si existe, lanza `ProductoYaExisteException` → **409 Conflict**

### 4. Persistencia (Pasos 16-20)
- Crea una nueva instancia de la entidad `Producto`
- El repositorio persiste en PostgreSQL (Docker) dentro de una transacción
- Retorna el producto guardado con todos sus datos

### 5. Mapeo y Respuesta (Pasos 21-25)
- El mapper convierte la entidad de dominio a DTO (`ProductoResponse`)
- Se genera el header `Location` con la URI del recurso creado
- Retorna **201 Created** con el producto creado

## Arquitectura Hexagonal

### Puertos y Adaptadores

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

### Ventajas del Diseño

1. **Independencia de Frameworks**: La lógica de negocio no depende de Jakarta, Quarkus o REST
2. **Testabilidad**: Los puertos permiten fácil mocking en tests unitarios
3. **Inversión de Dependencias**: El dominio no conoce los adaptadores
4. **Flexibilidad**: Fácil cambio de DB (Cosmos → PostgreSQL) o protocolo (REST → GraphQL)
5. **Contract-First**: La API está definida en OpenAPI antes de la implementación

## Casos de Error

### 400 Bad Request
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "El nombre del producto es obligatorio",
  "timestamp": "2026-02-09T10:30:00Z"
}
```

### 401 Unauthorized
```json
{
  "status": 401,
  "error": "Unauthorized",
  "message": "Token JWT inválido o expirado",
  "timestamp": "2026-02-09T10:30:00Z"
}
```

### 409 Conflict
```json
{
  "status": 409,
  "error": "Conflict",
  "message": "Ya existe un producto con el código P01",
  "timestamp": "2026-02-09T10:30:00Z"
}
```

## Ejemplo de Uso

### Request
```bash
curl -X POST https://tu-api.azurewebsites.net/api/productos \
  -H "Authorization: Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop HP ProBook",
    "descripcion": "Laptop HP ProBook 450 G10, Intel Core i7, 16GB RAM, 512GB SSD"
  }'
```

### Response (201 Created)
```http
HTTP/1.1 201 Created
Location: /api/productos/P01
Content-Type: application/json

{
  "codigo": "P01",
  "nombre": "Laptop HP ProBook",
  "descripcion": "Laptop HP ProBook 450 G10, Intel Core i7, 16GB RAM, 512GB SSD"
}
```

## Transaccionalidad

El método `ProductoService.ejecutar()` está anotado con `@Transactional`, lo que garantiza:

- **Atomicidad**: Si falla el guardado, se hace rollback completo
- **Consistencia**: El código generado es único y consistente
- **Aislamiento**: Operaciones concurrentes no generan códigos duplicados
- **Durabilidad**: Una vez confirmado, el producto persiste en PostgreSQL

## Referencias

- **OpenAPI Spec**: `/openapi/api-spec.yaml`
- **Implementación Resource**: `/src/main/java/com/miapp/adapter/in/rest/ProductoResource.java`
- **Servicio Dominio**: `/src/main/java/com/miapp/domain/service/ProductoService.java`
- **Excepciones**: `/src/main/java/com/miapp/domain/exception/`

