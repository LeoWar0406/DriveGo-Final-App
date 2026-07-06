# Validación realizada

Se revisó la estructura de archivos, rutas de backend, rutas de frontend y correspondencia con la rúbrica técnica.

No se pudo ejecutar una compilación real dentro del entorno de ChatGPT porque el sandbox no tiene Maven instalado y el Maven Wrapper requiere descargar Maven desde internet. El proyecto sí incluye `mvnw`, `mvnw.cmd`, `package.json`, `Dockerfile` y comandos para que se compile localmente o en Render/Vercel.

Validar localmente:

```bash
cd drivego-backend
./mvnw -DskipTests package
./mvnw spring-boot:run
```

```bash
cd drivego-frontend
npm install
npm run build
npm start
```
