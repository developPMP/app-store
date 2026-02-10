#!/bin/bash

# Script para subir el proyecto a GitHub
# Repositorio: https://github.com/developPMP/app-store.git

set -e  # Salir si hay error

echo "=========================================="
echo "📤 Subiendo proyecto a GitHub"
echo "=========================================="
echo ""

cd /Users/pmp/IA/arqv1/app-store

# Verificar si git está instalado
if ! command -v git &> /dev/null; then
    echo "❌ Git no está instalado"
    exit 1
fi
echo "✅ Git instalado: $(git --version)"

# Inicializar repositorio si no existe
if [ ! -d .git ]; then
    echo "📦 Inicializando repositorio git..."
    git init
    echo "✅ Repositorio inicializado"
else
    echo "✅ Repositorio git ya existe"
fi

# Configurar usuario
echo "👤 Configurando usuario..."
git config user.name "developPMP"
git config user.email "mr.pmp.develop@gmail.com"
echo "✅ Usuario configurado"

# Añadir archivos
echo "📝 Añadiendo archivos..."
git add -A
echo "✅ Archivos añadidos"

# Crear commit
echo "💾 Creando commit..."
git commit -m "feat: Migración de Oracle a PostgreSQL 16 en Docker

- Configuración de PostgreSQL 16 con Docker Compose
- Migración de adaptador Oracle a PostgreSQL
- Scripts de inicialización y verificación
- Actualización de dependencias (pom.xml)
- Actualización de configuración (application.properties)
- Documentación completa de la migración
- Diagramas de secuencia actualizados (Mermaid, PlantUML, StarUML)
- Datos de prueba incluidos
- Arquitectura hexagonal preservada
- Contract-First con OpenAPI mantenido" || echo "⚠️  Sin cambios para commitear"

# Renombrar rama a main
echo "🔄 Renombrando rama a main..."
git branch -M main
echo "✅ Rama renombrada"

# Añadir remoto
echo "🔗 Configurando remoto..."
git remote remove origin 2>/dev/null || true
git remote add origin https://github.com/developPMP/app-store.git
echo "✅ Remoto configurado"

# Verificar remoto
echo ""
echo "📡 Remoto configurado:"
git remote -v

# Push a GitHub
echo ""
echo "🚀 Subiendo a GitHub..."
git push -u origin main --force

echo ""
echo "=========================================="
echo "✅ Proyecto subido exitosamente a GitHub"
echo "=========================================="
echo ""
echo "🔗 URL: https://github.com/developPMP/app-store"
echo ""
echo "Próximos pasos:"
echo "  1. Visitar https://github.com/developPMP/app-store"
echo "  2. Verificar que todos los archivos están subidos"
echo "  3. Configurar rama protegida (opcional)"
echo "  4. Añadir colaboradores (opcional)"
echo ""

