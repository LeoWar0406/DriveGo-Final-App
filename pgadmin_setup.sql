-- Ejecutar en pgAdmin conectado al servidor PostgreSQL local.
-- Si la base de datos ya existe, omite este bloque o elimínala manualmente.
CREATE DATABASE drivego_db
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    CONNECTION LIMIT = -1;

-- Luego ejecuta el backend. Hibernate creará/actualizará las tablas automáticamente
-- por la configuración spring.jpa.hibernate.ddl-auto=update.
-- Usuarios demo creados al iniciar:
-- admin@drivego.com / 123456
-- leo@gmail.com / 123456
