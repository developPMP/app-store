# Guía Rápida - PostgreSQL en Docker para app-store

## ✅ Configuración Completada

Se ha migrado exitosamente de Oracle a **PostgreSQL 16** en Docker.

### 🐳 PostgreSQL está corriendo

```bash
# Verificar estado
docker-compose ps

# Ver logs
docker-compose logs postgres

# Conectarse a la base de datos
docker exec -it app-store-postgres psql -U app_user -d app_store
```

### 📊 Base de Datos Configurada

**Tabla**: `productos`
```sql
codigo VARCHAR(10) PRIMARY KEY
nombre VARCHAR(100) NOT NULL  
descripcion VARCHAR(500)
```

**Secuencia**: `seq_producto` (genera P01, P02, P03...)

### 🔧 Cambios Realizados

#### 1. Docker Compose (`docker-compose.yml`)
- PostgreSQL 16 Alpine
- Puerto: 5432
- Usuario: app_user
- Password: app_pass
- Base de datos: app_store
- Volume persistente para datos

#### 2. Script de Inicialización (`docker/init-db.sql`)
- Crea secuencia `seq_producto`
- Crea tabla `productos`
- Índices optimizados
- Permisos configurados

#### 3. POM.xml
❌ Removido:
- `quarkus-jdbc-oracle`
- Dependencias Oracle Security (NNE)

✅ Agregado:
- `quarkus-jdbc-postgresql`

#### 4. application.properties
```properties
quarkus.datasource.db-kind=postgresql
quarkus.datasource.jdbc.url=jdbc:postgresql://localhost:5432/app_store
quarkus.datasource.username=app_user
quarkus.datasource.password=app_pass
quarkus.hibernate-orm.dialect=org.hibernate.dialect.PostgreSQLDialect
```

#### 5. Adaptador PostgreSQL
Renombrado y actualizado:
- `oracle` → `postgresql` (package)
- `ProductoOracleAdapter` → `ProductoPostgreSQLAdapter`
- Consulta de secuencia: `SELECT nextval('seq_producto')`
- Nombres de tablas/columnas en minúsculas

### 🚀 Comandos Docker

```bash
# Iniciar PostgreSQL
docker-compose up -d

# Detener
docker-compose down

# Reiniciar
docker-compose restart postgres

# Ver logs en tiempo real
docker-compose logs -f postgres

# Eliminar todo (incluyendo datos)
docker-compose down -v
```

### 🧪 Probar la Conexión

```bash
# Desde el contenedor
docker exec -it app-store-postgres psql -U app_user -d app_store

# Ejecutar consultas
app_store=# SELECT * FROM productos;
app_store=# SELECT nextval('seq_producto');
app_store=# \dt
app_store=# \ds
app_store=# \q
```

### 📝 Datos de Prueba

```sql
-- Insertar productos de ejemplo
INSERT INTO productos (codigo, nombre, descripcion) VALUES
('P01', 'Laptop HP ProBook', 'Laptop HP ProBook 450 G10, Intel Core i7'),
('P02', 'Mouse Logitech', 'Mouse inalámbrico ergonómico'),
('P03', 'Teclado Mecánico', 'Teclado mecánico inalámbrico');

-- Verificar
SELECT * FROM productos ORDER BY codigo;
```

### ⚠️ Nota sobre Compilación

Si hay problemas con Maven, puede ser por:
1. Cache de Maven corrupto
2. Permisos de archivos
3. Versión de Java

**Solución temporal**: Usar IntelliJ IDEA para compilar:
- File → Reload All from Disk
- Build → Rebuild Project
- Run → Edit Configurations → Add Application

### 🎯 Próximos Pasos

1. **Compilar el proyecto** (IntelliJ o Maven)
2. **Ejecutar en modo dev**: `quarkus:dev`
3. **Probar endpoints**: http://localhost:8080/swagger-ui
4. **Verificar health**: http://localhost:8080/q/health

### 📚 Archivos Creados

- ✅ `docker-compose.yml` - Configuración de PostgreSQL
- ✅ `docker/init-db.sql` - Script de inicialización
- ✅ `docker/README.md` - Documentación completa
- ✅ `docker/.gitignore` - Excluye datos de Git
- ✅ Adaptador PostgreSQL migrado
- ✅ application.properties actualizado
- ✅ pom.xml actualizado

### 🔗 Recursos

- [PostgreSQL Docs](https://www.postgresql.org/docs/)
- [Quarkus PostgreSQL](https://quarkus.io/guides/datasource)
- Ver `docker/README.md` para más detalles

---

**Estado**: ✅ PostgreSQL configurado y funcionando  
**Pendiente**: Compilación de la aplicación Java

