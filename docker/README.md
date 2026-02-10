# PostgreSQL con Docker - Instrucciones

Este proyecto ahora usa **PostgreSQL 16** en Docker en lugar de Oracle.

## 🚀 Inicio Rápido

### 1. Levantar PostgreSQL con Docker Compose

```bash
# Iniciar el contenedor de PostgreSQL
docker-compose up -d

# Verificar que está corriendo
docker-compose ps

# Ver logs
docker-compose logs -f postgres
```

### 2. Verificar la Base de Datos

```bash
# Conectarse a PostgreSQL desde el contenedor
docker exec -it app-store-postgres psql -U app_user -d app_store

# O usando psql local (si lo tienes instalado)
psql -h localhost -p 5432 -U app_user -d app_store
# Password: app_pass
```

### 3. Ejecutar la Aplicación

```bash
# Compilar y ejecutar en modo dev
./mvnw clean quarkus:dev

# O ejecutar directamente
./mvnw quarkus:dev
```

La aplicación estará disponible en:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui
- **Health**: http://localhost:8080/q/health

## 📊 Esquema de Base de Datos

### Tabla `productos`

```sql
CREATE TABLE productos (
    codigo VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(500)
);
```

### Secuencia `seq_producto`

```sql
CREATE SEQUENCE seq_producto
    START WITH 1
    INCREMENT BY 1;
```

La secuencia genera códigos automáticos: P01, P02, P03, etc.

## 🔧 Comandos Útiles de Docker

```bash
# Detener los contenedores
docker-compose down

# Detener y eliminar volúmenes (BORRA DATOS)
docker-compose down -v

# Reiniciar el contenedor
docker-compose restart postgres

# Ver logs en tiempo real
docker-compose logs -f postgres

# Ejecutar comandos SQL directamente
docker exec -i app-store-postgres psql -U app_user -d app_store <<EOF
SELECT * FROM productos;
EOF
```

## 🗄️ Gestión de Datos

### Insertar datos de prueba

```sql
INSERT INTO productos (codigo, nombre, descripcion) VALUES
('P01', 'Laptop HP ProBook', 'Laptop HP ProBook 450 G10, Intel Core i7, 16GB RAM, 512GB SSD'),
('P02', 'Mouse Logitech MX Master', 'Mouse inalámbrico ergonómico con 7 botones programables'),
('P03', 'Teclado Mecánico Keychron K2', 'Teclado mecánico inalámbrico, switches Gateron Brown');
```

### Consultar productos

```sql
-- Ver todos los productos
SELECT * FROM productos ORDER BY codigo;

-- Buscar por nombre
SELECT * FROM productos WHERE UPPER(nombre) LIKE UPPER('%laptop%');

-- Contar productos
SELECT COUNT(*) FROM productos;
```

### Resetear secuencia

```sql
-- Si necesitas resetear la secuencia
ALTER SEQUENCE seq_producto RESTART WITH 1;

-- Eliminar todos los productos
DELETE FROM productos;
```

## 🔐 Configuración de Seguridad

### Credenciales por defecto (Desarrollo)

- **Database**: app_store
- **Usuario**: app_user
- **Password**: app_pass
- **Puerto**: 5432

### Variables de Entorno (Producción)

```bash
export DB_USER=tu_usuario_prod
export DB_PASSWORD=tu_password_seguro
```

O crea un archivo `.env`:

```env
DB_USER=app_user
DB_PASSWORD=app_pass
```

## 📦 Backup y Restore

### Crear backup

```bash
# Backup completo
docker exec app-store-postgres pg_dump -U app_user app_store > backup.sql

# Backup solo datos
docker exec app-store-postgres pg_dump -U app_user -a app_store > backup_data.sql

# Backup solo esquema
docker exec app-store-postgres pg_dump -U app_user -s app_store > backup_schema.sql
```

### Restaurar backup

```bash
# Restaurar desde backup
docker exec -i app-store-postgres psql -U app_user app_store < backup.sql
```

## 🧪 Testing

El proyecto usa H2 in-memory para tests (no afecta a PostgreSQL):

```bash
# Ejecutar tests
./mvnw test

# Ejecutar tests en modo continuo
./mvnw quarkus:test
```

## 🔄 Migración desde Oracle

### Diferencias principales

| Oracle | PostgreSQL |
|--------|------------|
| `SEQ_PRODUCTO.NEXTVAL FROM DUAL` | `nextval('seq_producto')` |
| `PRODUCTOS` (mayúsculas) | `productos` (minúsculas) |
| `VARCHAR2` | `VARCHAR` |
| `NUMBER` | `INTEGER`, `BIGINT`, `NUMERIC` |

### Cambios realizados

✅ **pom.xml**: 
- Reemplazado `quarkus-jdbc-oracle` → `quarkus-jdbc-postgresql`
- Eliminadas dependencias de Oracle Security (NNE)

✅ **application.properties**:
- Dialecto: `PostgreSQLDialect`
- URL: `jdbc:postgresql://localhost:5432/app_store`

✅ **Adaptador**:
- Renombrado: `ProductoOracleAdapter` → `ProductoPostgreSQLAdapter`
- Actualizada consulta de secuencia

✅ **Entidades**:
- Nombres de tablas y columnas en minúsculas
- Package: `com.miapp.adapter.out.postgresql`

## 📚 Recursos

- [PostgreSQL Official Docs](https://www.postgresql.org/docs/)
- [Quarkus PostgreSQL Guide](https://quarkus.io/guides/datasource)
- [Docker PostgreSQL Image](https://hub.docker.com/_/postgres)

## 🐛 Troubleshooting

### Error: "Connection refused"
```bash
# Verificar que el contenedor está corriendo
docker-compose ps

# Reiniciar el contenedor
docker-compose restart postgres
```

### Error: "Database does not exist"
```bash
# Recrear el contenedor desde cero
docker-compose down -v
docker-compose up -d
```

### Error: "Port 5432 already in use"
```bash
# Verificar qué está usando el puerto
lsof -i :5432

# Cambiar el puerto en docker-compose.yml
ports:
  - "5433:5432"  # Usa 5433 externamente
```

### Ver logs de Hibernate
Activa el log SQL en `application.properties`:
```properties
quarkus.hibernate-orm.log.sql=true
quarkus.hibernate-orm.log.bind-parameters=true
```

## 🎯 Próximos Pasos

- [ ] Configurar pool de conexiones optimizado
- [ ] Implementar migraciones con Flyway o Liquibase
- [ ] Configurar réplicas de lectura
- [ ] Implementar cache con Redis
- [ ] Configurar métricas con Prometheus

