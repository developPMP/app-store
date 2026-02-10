# 📤 Instrucciones para Subir el Proyecto a GitHub

## Repositorio Destino
🔗 **https://github.com/developPMP/app-store.git**

---

## ⚡ Opción 1: Script Automatizado

```bash
cd /Users/pmp/IA/arqv1/app-store
./subir-a-github.sh
```

---

## 🔧 Opción 2: Comandos Manuales

### Paso 1: Navegar al directorio del proyecto
```bash
cd /Users/pmp/IA/arqv1/app-store
```

### Paso 2: Inicializar repositorio Git (si no existe)
```bash
git init
```

### Paso 3: Configurar usuario de Git
```bash
git config user.name "developPMP"
git config user.email "mr.pmp.develop@gmail.com"
```

### Paso 4: Añadir todos los archivos
```bash
git add -A
```

### Paso 5: Crear commit inicial
```bash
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
- Contract-First con OpenAPI mantenido"
```

### Paso 6: Renombrar rama a main
```bash
git branch -M main
```

### Paso 7: Añadir repositorio remoto
```bash
git remote add origin https://github.com/developPMP/app-store.git
```

### Paso 8: Subir al repositorio remoto
```bash
git push -u origin main
```

Si el repositorio ya existe en GitHub y quieres sobrescribir:
```bash
git push -u origin main --force
```

---

## 🔐 Autenticación

### Si usas HTTPS:
Necesitarás un **Personal Access Token** de GitHub:

1. Ve a GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Generate new token (classic)
3. Selecciona scopes: `repo` (completo)
4. Copia el token
5. Cuando hagas `git push`, usa el token como password

### Si usas SSH:
```bash
# Cambiar la URL del remoto a SSH
git remote set-url origin git@github.com:developPMP/app-store.git

# Luego push
git push -u origin main
```

---

## ✅ Verificación

Después de subir, verifica en:
👉 **https://github.com/developPMP/app-store**

Deberías ver:
- ✅ README.md principal
- ✅ Carpeta `docker/` con PostgreSQL setup
- ✅ Carpeta `docs/` con diagramas
- ✅ Carpeta `src/` con código Java
- ✅ `docker-compose.yml`
- ✅ `pom.xml`
- ✅ Scripts: `verificar-postgresql.sh`, `insertar-datos-prueba.sh`

---

## 📊 Estructura que se subirá

```
app-store/
├── .gitignore
├── README.md ⭐
├── MIGRACION_COMPLETA.md
├── POSTGRESQL_MIGRATION.md
├── docker-compose.yml
├── pom.xml
├── verificar-postgresql.sh
├── insertar-datos-prueba.sh
├── subir-a-github.sh
├── docker/
│   ├── init-db.sql
│   ├── README.md
│   └── .gitignore
├── docs/
│   ├── README.md
│   ├── crear-producto-secuencia.md
│   ├── crear-producto-secuencia.puml
│   └── crear-producto-secuencia.mdj
├── openapi/
│   └── api-spec.yaml
└── src/
    ├── main/
    │   ├── java/com/miapp/
    │   └── resources/
    └── test/
        └── java/com/miapp/
```

**Nota**: Los archivos en `.gitignore` no se subirán:
- `target/` (compilados)
- `.idea/` (IntelliJ)
- `postgres_data/` (datos Docker)
- `.DS_Store` (Mac)
- `pom_backup.xml`, `pom_new.xml`

---

## 🚨 Troubleshooting

### Error: "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/developPMP/app-store.git
```

### Error: "Authentication failed"
- Usa un Personal Access Token en lugar de password
- O configura SSH keys

### Error: "! [rejected] main -> main (fetch first)"
```bash
# Forzar push (¡cuidado! sobrescribe el remoto)
git push -u origin main --force
```

### Ver estado del repositorio
```bash
git status
git log --oneline
git remote -v
```

---

## 🎯 Próximos Pasos (después de subir)

1. **Configurar GitHub Actions** (CI/CD)
   - Crear `.github/workflows/build.yml`
   - Tests automáticos
   - Build en cada push

2. **Añadir badges al README**
   ```markdown
   ![Build Status](https://github.com/developPMP/app-store/workflows/Build/badge.svg)
   ```

3. **Proteger rama main**
   - Settings → Branches → Add rule
   - Require pull request reviews

4. **Añadir colaboradores**
   - Settings → Collaborators

5. **Crear releases/tags**
   ```bash
   git tag -a v1.0.0 -m "Release 1.0.0 - PostgreSQL Migration"
   git push origin v1.0.0
   ```

---

## 📞 Ayuda

Si tienes problemas, ejecuta:
```bash
cd /Users/pmp/IA/arqv1/app-store
git status
git remote -v
```

Y comparte la salida para diagnosticar el problema.

