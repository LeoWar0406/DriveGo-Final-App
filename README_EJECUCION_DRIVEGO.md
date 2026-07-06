# DriveGo Final App

Proyecto preparado para el TF de Arquitectura de Aplicaciones Web.

## Estructura

```txt
DriveGo_Final_App/
├── drivego-backend       # Spring Boot REST API + JWT + Swagger + PostgreSQL
├── drivego-frontend      # Angular + Angular Material + responsive web app
├── drivego-landing       # Landing page estática HTML/CSS/JS
├── pgadmin_setup.sql     # Script mínimo para crear la base de datos
└── render.yaml           # Configuración sugerida para backend en Render
```

## Funcionalidades incluidas

- Landing Page ultra llamativa y responsive.
- Frontend Angular con estructura similar a los ejemplos de clase.
- Login y registro con JWT.
- Roles `ROLE_USER` y `ROLE_ADMIN`.
- Catálogo de escuelas con filtros.
- Crear, consultar y cancelar reservas.
- Panel admin para escuelas, usuarios, reservas y reportes.
- Swagger/OpenAPI.
- Integración con 2 APIs externas:
  - OpenStreetMap Nominatim para geocodificación.
  - Open-Meteo para clima actual.
- Términos y condiciones.
- Accesibilidad básica con etiquetas ARIA y diseño responsive.
- Archivos para despliegue con Docker, Render y Vercel.

## 1. Crear base de datos en pgAdmin

Opción rápida desde Query Tool:

```sql
CREATE DATABASE drivego_db
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    CONNECTION LIMIT = -1;
```

También puedes abrir el archivo `pgadmin_setup.sql` y ejecutarlo.

## 2. Configurar credenciales PostgreSQL

Archivo:

```txt
drivego-backend/src/main/resources/application.properties
```

Por defecto está así:

```properties
spring.datasource.url=${DATABASE_URL:jdbc:postgresql://localhost:5432/drivego_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}
```

Si tu PostgreSQL local usa otra contraseña, puedes cambiar `postgres` por tu contraseña o ejecutar con variables de entorno.

Ejemplo Windows PowerShell:

```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="TU_PASSWORD_DE_PGADMIN"
$env:DATABASE_URL="jdbc:postgresql://localhost:5432/drivego_db"
```

Ejemplo macOS/Linux:

```bash
export DB_USERNAME=postgres
export DB_PASSWORD=TU_PASSWORD_DE_PGADMIN
export DATABASE_URL=jdbc:postgresql://localhost:5432/drivego_db
```

## 3. Ejecutar backend

```bash
cd drivego-backend
./mvnw spring-boot:run
```

En Windows:

```powershell
cd drivego-backend
.\mvnw.cmd spring-boot:run
```

URLs importantes:

```txt
API:        http://localhost:8080/api
Swagger:    http://localhost:8080/swagger-ui.html
Health:     http://localhost:8080/actuator/health
```

Usuarios demo:

```txt
Admin:   admin@drivego.com / 123456
Usuario: leo@gmail.com / 123456
```

## 4. Ejecutar frontend Angular

```bash
cd drivego-frontend
npm install
npm start
```

URL:

```txt
http://localhost:4200
```

## 5. Ejecutar landing estática

Puedes abrir directamente:

```txt
drivego-landing/index.html
```

O levantar un servidor local:

```bash
cd drivego-landing
python -m http.server 5500
```

URL:

```txt
http://localhost:5500
```

## 6. Ejecutar con Docker

Backend + PostgreSQL:

```bash
cd drivego-backend
docker compose up --build
```

Frontend:

```bash
cd drivego-frontend
docker compose up --build
```

## 7. Subir a GitHub

Desde la carpeta `DriveGo_Final_App`:

```bash
git init
git add .
git commit -m "feat: implement DriveGo final app with backend frontend landing reports and external APIs"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/DriveGo-Final-App.git
git push -u origin main
```

Ramas sugeridas para evidenciar GitFlow:

```bash
git checkout -b develop
git checkout -b feature/backend-reports
git checkout -b feature/angular-frontend
git checkout -b feature/landing-page
git checkout -b feature/deployment-config
```

## 8. Desplegar backend en Render

1. Crear PostgreSQL en Render.
2. Crear Web Service desde GitHub.
3. Elegir Docker.
4. Root directory: `drivego-backend`.
5. Health check path: `/actuator/health`.
6. Agregar variables:

```txt
DATABASE_URL=jdbc:postgresql://HOST:PORT/DATABASE
DB_USERNAME=USUARIO
DB_PASSWORD=PASSWORD
JWT_SECRET=drivegoSecretKey2026DrivegoSecretKey2026DrivegoSecretKey2026DrivegoSecretKey2026
APP_CORS_ALLOWED_ORIGINS=https://TU_FRONTEND.vercel.app,https://TU_LANDING.vercel.app
```

## 9. Desplegar frontend en Vercel

Antes de desplegar, editar:

```txt
drivego-frontend/src/environments/environment.prod.ts
```

Cambiar:

```ts
apiURL: 'https://TU_BACKEND_DESPLEGADO/api'
```

Configuración Vercel:

```txt
Root directory: drivego-frontend
Build command: npm run build
Output directory: dist/drivego-frontend/browser
```

## 10. Desplegar landing

Configuración Vercel o Netlify:

```txt
Root directory: drivego-landing
Output directory: .
```

Luego cambia en `drivego-landing/script.js` la URL local por la URL real del frontend.
