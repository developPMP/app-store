-- ==================== SCHEMA SETUP ====================
-- Base de datos: app_store
-- Usuario: app_user
-- Este script se ejecuta automáticamente al iniciar el contenedor

-- ==================== SEQUENCES ====================
CREATE SEQUENCE IF NOT EXISTS seq_producto
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;

-- ==================== TABLES ====================
CREATE TABLE IF NOT EXISTS productos (
    codigo VARCHAR(10) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(500),
    CONSTRAINT chk_nombre_no_vacio CHECK (LENGTH(TRIM(nombre)) > 0)
);

-- ==================== INDEXES ====================
CREATE INDEX IF NOT EXISTS idx_productos_nombre ON productos (nombre);
CREATE INDEX IF NOT EXISTS idx_productos_nombre_upper ON productos (UPPER(nombre));

-- ==================== INITIAL DATA (Opcional) ====================
-- INSERT INTO productos (codigo, nombre, descripcion) VALUES
-- ('P01', 'Laptop HP ProBook', 'Laptop HP ProBook 450 G10, Intel Core i7, 16GB RAM, 512GB SSD'),
-- ('P02', 'Mouse Logitech MX Master', 'Mouse inalámbrico ergonómico con 7 botones programables'),
-- ('P03', 'Teclado Mecánico Keychron K2', 'Teclado mecánico inalámbrico, switches Gateron Brown');

-- ==================== PERMISSIONS ====================
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO app_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO app_user;

-- ==================== AUDIT INFO ====================
COMMENT ON TABLE productos IS 'Catálogo de productos de la tienda';
COMMENT ON COLUMN productos.codigo IS 'Código único del producto (formato: P01, P02, ...)';
COMMENT ON COLUMN productos.nombre IS 'Nombre del producto';
COMMENT ON COLUMN productos.descripcion IS 'Descripción detallada del producto';

