# salon-belleza-fullstack

Proyecto full-stack dockerizado para un salon de belleza con microservicios Spring Boot y frontend React.

## Stack

- Java 21, Spring Boot, Maven.
- React + Vite + Axios.
- PostgreSQL para `auth-service` y `products-service`.
- MySQL para `appointments-service`.
- Docker Compose.

## Estructura

```text
backend/auth-service
backend/appointments-service
backend/products-service
frontend
```

## Ejecutar con Docker

```bash
docker compose up --build
```

Servicios:

- Frontend: http://localhost:5173
- Auth API: http://localhost:8081/api/auth
- Appointments API: http://localhost:8082/api/appointments
- Products API: http://localhost:8083/api/services

Usuario inicial:

- Email: `admin@salon.com`
- Password: `Admin12345`
- Rol: `ADMIN`

## Ejecucion local sin Docker

1. Levanta PostgreSQL y crea las bases `salon_auth` y `salon_products`.
2. Levanta MySQL y crea la base `salon_appointments`.
3. Exporta las variables de `.env.example` o ajusta cada `application.yml`.
4. Ejecuta cada microservicio:

```bash
cd backend/auth-service && mvn spring-boot:run
cd backend/appointments-service && mvn spring-boot:run
cd backend/products-service && mvn spring-boot:run
```

5. Ejecuta el frontend:

```bash
cd frontend
npm install
npm run dev
```

## Railway

1. Crea un proyecto en Railway.
2. Agrega dos bases de datos: PostgreSQL y MySQL.
3. Crea un servicio por cada carpeta:
   - `backend/auth-service`
   - `backend/appointments-service`
   - `backend/products-service`
   - `frontend`
4. Configura en cada servicio las variables `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD` y `JWT_SECRET`.
5. En frontend configura:
   - `VITE_API_BASE_AUTH=https://tu-auth.up.railway.app/api`
   - `VITE_API_BASE_APPOINTMENTS=https://tu-appointments.up.railway.app/api`
   - `VITE_API_BASE_PRODUCTS=https://tu-products.up.railway.app/api`
6. Usa los Dockerfile incluidos. Railway detecta cada servicio desde su directorio raiz configurado.
