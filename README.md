# Plataforma de Gestion de Proyectos

Implementacion para entrevista tecnica con un backend REST (Spring Boot) y un frontend sencillo (React) para gestionar tareas.

## Lo que incluye

- Modelo de datos para proyectos, tareas, recursos, tipos de recurso y seguimiento de tiempo.
- API REST para:
	- crear/listar proyectos,
	- ver recursos asignados por proyecto,
	- crear/listar tipos de recurso,
	- crear/listar recursos,
	- crear/editar/eliminar tareas,
	- registrar tiempo por tarea,
	- consultar tiempo total por tarea y por proyecto.
- Frontend React para CRUD de tareas y vista de recursos asignados por proyecto.

## Diagrama ER y base de datos

- Diagrama ER: Imagen adjunta.
- Script SQL: `docs/database/schema.sql`
- Datos de ejemplo: `docs/database/schema-seed.sql`

La aplicacion usa H2 persistente en archivo local (`./data/projectdb`) para facilitar pruebas rapidas en local. Con Docker Compose se conecta a Oracle.

## Backend

Backend construido con Spring Boot 3 (Java) y Spring Data JPA. Expone endpoints REST para proyectos, tareas, recursos y reportes; usa H2 en local y Oracle cuando se levanta con Docker Compose.

```bash
mvn -pl service-a spring-boot:run
```

API base: `http://localhost:8080`

Consola H2: `http://localhost:8080/h2-console`

## Frontend

Frontend construido con React y Vite. Consume la API REST del backend para crear/editar tareas y consultar recursos por proyecto.

```bash
cd frontend
npm install
npm run dev
```

Frontend: `http://localhost:5173`

## Ejecutar con Docker Compose (Oracle)

```bash
docker compose up --build
```

Servicios:

- Oracle: `localhost:1521` (servicio `oracle-db`, usuario `app`, password `app`)
- Backend: `http://localhost:8080`
- Frontend: `http://localhost:5173`

Notas:

- En compose, el backend usa Oracle y no ejecuta `data.sql` automaticamente.
- En ejecucion local sin compose, el backend sigue usando H2 por defecto.

## Cargar esquema y datos en Oracle

1. Con el stack arriba (`docker compose up --build`), entramos a la db con DBeaver.

2. Ejecuta el esquema y luego los datos de ejemplo.

## Endpoints REST

### Proyectos

- `GET /api/projects`
	- Devuelve todos los proyectos registrados.

- `POST /api/projects`
	- Crea un proyecto nuevo.
	- Body ejemplo:

```json
{
	"name": "Portal Clientes",
	"description": "Redisenio del portal web",
	"startDate": "2026-04-01",
	"estimatedEndDate": "2026-07-15"
}
```

- `GET /api/projects/{id}/resources`
	- Lista los recursos asignados a un proyecto especifico.

### Tipos de recurso

- `GET /api/type-resources`
	- Lista los tipos de recurso disponibles (Programador, UI, QA, etc).

- `POST /api/type-resources`
	- Crea un tipo de recurso.
	- Body ejemplo:

```json
{
	"name": "QA"
}
```

### Recursos

- `GET /api/resources`
	- Devuelve todos los recursos del equipo con su tipo.

- `POST /api/resources`
	- Crea un recurso y lo asocia a un tipo existente.
	- Body ejemplo:

```json
{
	"name": "Ana Backend",
	"available": true,
	"typeResourceId": 1
}
```

### Tareas

- `GET /api/tasks`
	- Lista tareas. Puedes filtrar por proyecto con `?projectId={id}`.

- `POST /api/tasks`
	- Crea una tarea y la vincula al proyecto indicado.
	- Body ejemplo:

```json
{
	"name": "Configurar API",
	"description": "Crear endpoints de tareas",
	"status": "EN_PROGRESO",
	"dueDate": "2026-04-25",
	"projectId": 1
}
```

- `PUT /api/tasks/{id}`
	- Actualiza nombre, descripcion, estado, fecha de vencimiento y proyecto de la tarea.

- `DELETE /api/tasks/{id}`
	- Elimina una tarea por id.

### Seguimiento de tiempo

- `POST /api/time-entries`
	- Registra minutos dedicados por un recurso a una tarea.
	- Body ejemplo:

```json
{
	"taskId": 1,
	"resourceId": 2,
	"minutesSpent": 90,
	"entryDate": "2026-04-13",
	"notes": "Maquetacion inicial"
}
```

### Reportes

- `GET /api/reports/tasks/{taskId}/total-time`
	- Retorna el total de tiempo invertido en una tarea (minutos y horas).

- `GET /api/reports/projects/{projectId}/total-time`
	- Retorna el total de tiempo invertido en un proyecto (sumando sus tareas).
