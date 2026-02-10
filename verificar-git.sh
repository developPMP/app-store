#!/bin/bash

# Verificar configuración de Git

echo "=========================================="
echo "🔍 Configuración de Git"
echo "=========================================="
echo ""

cd /Users/pmp/IA/arqv1/app-store

echo "📧 Email: $(git config user.email)"
echo "👤 Nombre: $(git config user.name)"
echo ""

echo "🔗 Remotos configurados:"
git remote -v 2>/dev/null || echo "  (ninguno)"
echo ""

echo "🌿 Rama actual:"
git branch --show-current 2>/dev/null || echo "  (no inicializado)"
echo ""

echo "=========================================="
echo "✅ Verificación completada"
echo "=========================================="

