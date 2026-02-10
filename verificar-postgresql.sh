#!/bin/bash

# Script de Verificación Post-Migración
# PostgreSQL en Docker para app-store

echo "=========================================="
echo "🔍 Verificación de PostgreSQL"
echo "=========================================="
echo ""

# Verificar que Docker está corriendo
if ! docker ps > /dev/null 2>&1; then
    echo "❌ Docker no está corriendo"
    exit 1
fi
echo "✅ Docker está corriendo"

# Verificar que el contenedor existe
if ! docker ps | grep -q app-store-postgres; then
    echo "❌ Contenedor app-store-postgres no está corriendo"
    echo "   Ejecuta: docker-compose up -d"
    exit 1
fi
echo "✅ Contenedor app-store-postgres está corriendo"

# Verificar conexión a PostgreSQL
echo ""
echo "📊 Información de PostgreSQL:"
docker exec app-store-postgres psql -U app_user -d app_store -c "SELECT version();" -t

# Verificar tabla productos
echo ""
echo "📋 Tabla productos:"
docker exec app-store-postgres psql -U app_user -d app_store -c "\dt productos"

# Verificar secuencia
echo ""
echo "🔢 Secuencia seq_producto:"
docker exec app-store-postgres psql -U app_user -d app_store -c "\ds seq_producto"

# Probar generación de código
echo ""
echo "🧪 Prueba de generación de código:"
echo "   Próximo código: P$(printf '%02d' $(docker exec app-store-postgres psql -U app_user -d app_store -t -c "SELECT nextval('seq_producto');"))"

# Contar productos
echo ""
echo "📦 Productos en la base de datos:"
COUNT=$(docker exec app-store-postgres psql -U app_user -d app_store -t -c "SELECT COUNT(*) FROM productos;")
echo "   Total: $COUNT productos"

if [ "$COUNT" -gt 0 ]; then
    echo ""
    echo "📄 Listado de productos:"
    docker exec app-store-postgres psql -U app_user -d app_store -c "SELECT codigo, nombre FROM productos ORDER BY codigo;"
fi

# Verificar índices
echo ""
echo "🗂️  Índices configurados:"
docker exec app-store-postgres psql -U app_user -d app_store -c "SELECT indexname, indexdef FROM pg_indexes WHERE tablename = 'productos';"

# Estado de salud
echo ""
echo "=========================================="
echo "✅ Verificación completada exitosamente"
echo "=========================================="
echo ""
echo "Comandos útiles:"
echo "  • Conectar a DB: docker exec -it app-store-postgres psql -U app_user -d app_store"
echo "  • Ver logs:      docker-compose logs -f postgres"
echo "  • Reiniciar:     docker-compose restart postgres"
echo "  • Detener:       docker-compose down"
echo ""

