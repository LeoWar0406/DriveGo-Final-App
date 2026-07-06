# Checklist de cumplimiento técnico DriveGo TF

| Requisito del programa | Implementación incluida |
|---|---|
| Landing Page | `drivego-landing` estática + landing Angular en `/` |
| Frontend Web Application | `drivego-frontend` Angular + Angular Material |
| RESTful API propia | `drivego-backend` Spring Boot |
| Base de datos | PostgreSQL + JPA + `pgadmin_setup.sql` |
| Seguridad | JWT, BCrypt, roles `ROLE_USER` y `ROLE_ADMIN`, AuthGuard e interceptor |
| Swagger/OpenAPI | `/swagger-ui.html` |
| Responsive Web Design | CSS responsive en landing y componentes Angular |
| Reportes | API `/api/reportes/*` + dashboard Angular `/admin/reportes` |
| API externa 1 | OpenStreetMap Nominatim para geocodificación |
| API externa 2 | Open-Meteo Forecast API para clima |
| Términos y condiciones | `drivego-landing/terminos.html` y ruta Angular `/terminos` |
| i18n base | `src/assets/i18n/es-419.json` y `en-US.json` |
| a11y base | `aria-label`, HTML semántico, contraste, navegación clara |
| Despliegue backend | Dockerfile + `render.yaml` + health endpoint `/actuator/health` |
| Despliegue frontend | Dockerfile + `vercel.json` |
| GitFlow | comandos sugeridos en `README_EJECUCION_DRIVEGO.md` |
