# FutManager

FutManager es una aplicacion full stack academica para 1 DAM. Permite gestionar jugadores, equipos, cartas visuales tipo FUT y alineaciones dinamicas. Incluye datos demo con equipos y jugadores reconocibles; las fotos, escudos o imagenes externas se cargan mediante URL/campo de formulario, no como assets oficiales dentro del repositorio.

## Tecnologias

- Backend: Java 17, Spring Boot, Spring Web, Spring Data JPA, Spring Validation, MySQL Driver.
- Frontend: React, Vite, CSS propio y Fetch.
- Base de datos: MySQL 8 mediante Docker Compose.
- Testing: JUnit 5, Spring Boot Test, H2 solo para tests.

## Estructura

```text
FutManager/
├── backend/
│   ├── pom.xml
│   └── src/main/java/com/futmanager/
│       ├── controller/
│       ├── service/
│       ├── repository/
│       ├── entity/
│       ├── dto/
│       ├── mapper/
│       ├── exception/
│       └── testresults/
├── frontend/
│   ├── package.json
│   └── src/
│       ├── api/
│       ├── components/
│       ├── pages/
│       └── styles/
├── docker-compose.yml
├── docs/
└── .codex/
```

## Docker y MySQL

`docker-compose.yml` levanta MySQL 8 con base de datos `futmanager`, usuario `futmanager_user`, password `futmanager_pass`, root password `root` y puerto local `3310:3306`.

```bash
docker compose up -d
```

## Backend

```bash
cd backend
mvn clean test
mvn spring-boot:run
```

Backend: `http://localhost:8082`

La app real usa MySQL del contenedor. El perfil de test usa H2 en memoria solo para ejecutar JUnit sin depender de Docker.

## Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend: `http://localhost:5174`

La variable `VITE_API_URL` permite apuntar el frontend a otra API:

```bash
VITE_API_URL=http://localhost:8082/api npm run dev
```

## Endpoints principales

Jugadores:

- `GET /api/jugadores`
- `GET /api/jugadores/{id}`
- `POST /api/jugadores`
- `PUT /api/jugadores/{id}`
- `DELETE /api/jugadores/{id}`
- `GET /api/jugadores?posicion=MC`
- `GET /api/jugadores?mediaMin=85`
- `GET /api/jugadores?equipoId=1`

Equipos:

- `GET /api/equipos`
- `GET /api/equipos/{id}`
- `POST /api/equipos`
- `PUT /api/equipos/{id}`
- `DELETE /api/equipos/{id}`
- `GET /api/equipos/{id}/jugadores`

Cartas FUT:

- `GET /api/cartas`
- `GET /api/cartas/{id}`
- `POST /api/cartas`
- `PUT /api/cartas/{id}`
- `DELETE /api/cartas/{id}`

Alineaciones:

- `GET /api/equipos/{id}/alineacion`
- `POST /api/alineaciones`
- `PUT /api/alineaciones/{id}`
- `DELETE /api/alineaciones/{id}`

Tests:

- `GET /api/test-results`

## DTOs y mappers

Los controllers reciben DTOs de peticion y devuelven DTOs de respuesta. No se devuelven entidades JPA directamente.

Ejemplos:

- `JugadorRequestDTO`: datos del formulario y `equipoId`.
- `JugadorResponseDTO`: datos del jugador, `equipoId` y `equipoNombre`.
- `EquipoResponseDTO`: incluye `totalJugadores` para evitar devolver la lista completa.
- `CartaFUTResponseDTO`: incluye `jugadorId` y `jugadorNombre`.
- `AlineacionResponseDTO`: devuelve equipo, formacion y posiciones con datos de jugador/carta para pintar el campo.

Los mappers son manuales (`JugadorMapper`, `EquipoMapper`, `CartaFUTMapper`) para que el flujo Entity/DTO sea facil de revisar en clase.

`CartaFUT` usa relacion `ManyToOne` hacia `Jugador`. Asi un jugador puede tener varias versiones de carta visual, y el service garantiza que no se creen cartas para jugadores inexistentes.

## Endpoint `/api/test-results`

Lee los XML reales de Maven Surefire en `backend/target/surefire-reports` o `target/surefire-reports`.

Para generar resultados:

```bash
cd backend
mvn clean test
```

Despues se pueden ver en:

```text
http://localhost:8082/api/test-results
```

El frontend consume ese endpoint en la pestaña `JUnit`.

## Gestor de alineaciones

La pestaña `Alineaciones` permite seleccionar equipo y formacion, autocompletar el once, mover jugadores con drag and drop, mandar jugadores al banquillo y guardar el resultado en backend. Cada posicion guarda `slot`, `posicion`, coordenadas `x/y`, jugador y si es titular.

Los jugadores pueden tener `fotoUrl` o una imagen cargada desde el formulario. Si no hay foto real, el frontend usa retratos generados locales como fallback visual.

El seed incluye algunas `fotoUrl` de Wikimedia Commons para jugadores destacados y se pueden editar desde la web.

## Migracion SQL

Si se trabaja sobre una base MySQL ya existente y no se quiere depender de `ddl-auto=update`, el script manual esta en:

```text
docs/migracion_alineaciones.sql
```

## Errores comunes

- MySQL no conecta: ejecuta `docker compose up -d` y revisa que el puerto `3310` este libre.
- `Access denied` en MySQL: usa las credenciales exactas de `application.properties`.
- No aparecen tests en React: ejecuta primero `cd backend && mvn clean test`.
- CORS en React: el backend permite `http://localhost:5174`.
- Puerto ocupado en Vite: FutManager usa `5174`; si lo cambias, ajusta tambien CORS.
- Puertos de FutManager: frontend `5174`, backend `8082` y MySQL local `3310`.

## Mejora tecnica backend

Se anadio el modulo de alineaciones con DTOs y mapper manual propio (`AlineacionRequestDTO`, `AlineacionResponseDTO`, `AlineacionMapper`). La mejora principal es que el service valida reglas de negocio antes de persistir: jugadores duplicados, slots duplicados, coordenadas fuera de rango, formaciones no permitidas y jugadores que no pertenecen al equipo. Asi el frontend puede ser visual y flexible sin dejar datos inconsistentes en MySQL.

## Apartado academico

Proyecto FutManager para actividad academica de 1 DAM. Incluye CRUD completo, MySQL Docker, DTOs, mappers, validaciones, manejo global de errores, tests JUnit, endpoint de resultados de tests, frontend React y documentacion.
