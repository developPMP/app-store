#!/bin/bash

# Script para insertar datos de prueba en PostgreSQL
# app-store - Productos de ejemplo

echo "=========================================="
echo "📦 Insertando datos de prueba"
echo "=========================================="
echo ""

# Verificar que el contenedor está corriendo
if ! docker ps | grep -q app-store-postgres; then
    echo "❌ Contenedor PostgreSQL no está corriendo"
    echo "   Ejecuta: docker-compose up -d"
    exit 1
fi

# Insertar productos de prueba
docker exec -i app-store-postgres psql -U app_user -d app_store <<EOF
-- Limpiar datos existentes (opcional)
-- DELETE FROM productos;
-- ALTER SEQUENCE seq_producto RESTART WITH 1;

-- Insertar productos de ejemplo
INSERT INTO productos (codigo, nombre, descripcion) VALUES
('P01', 'Laptop HP ProBook 450 G10', 'Laptop HP ProBook 450 G10, Intel Core i7-1355U, 16GB DDR4 RAM, 512GB SSD NVMe, Pantalla 15.6" Full HD, Windows 11 Pro'),
('P02', 'Mouse Logitech MX Master 3S', 'Mouse inalámbrico ergonómico Logitech MX Master 3S, 8 botones programables, sensor 8000 DPI, batería recargable, compatible con múltiples dispositivos'),
('P03', 'Teclado Mecánico Keychron K2', 'Teclado mecánico inalámbrico Keychron K2 V2, switches Gateron Brown, retroiluminación RGB, compatible con Mac y Windows, batería 4000mAh'),
('P04', 'Monitor Dell UltraSharp U2723DE', 'Monitor Dell UltraSharp 27" QHD (2560x1440), IPS, 99% sRGB, USB-C 90W, altura ajustable, ideal para diseño y programación'),
('P05', 'Auriculares Sony WH-1000XM5', 'Auriculares inalámbricos Sony WH-1000XM5 con cancelación de ruido líder de la industria, 30 horas de batería, Bluetooth 5.2, audio de alta resolución')
ON CONFLICT (codigo) DO NOTHING;

-- Mostrar productos insertados
SELECT * FROM productos ORDER BY codigo;
EOF

echo ""
echo "=========================================="
echo "✅ Datos insertados exitosamente"
echo "=========================================="
echo ""
echo "Comandos útiles:"
echo "  • Ver productos:  docker exec app-store-postgres psql -U app_user -d app_store -c 'SELECT * FROM productos;'"
echo "  • Contar:         docker exec app-store-postgres psql -U app_user -d app_store -c 'SELECT COUNT(*) FROM productos;'"
echo "  • Limpiar:        docker exec app-store-postgres psql -U app_user -d app_store -c 'DELETE FROM productos;'"
echo ""

