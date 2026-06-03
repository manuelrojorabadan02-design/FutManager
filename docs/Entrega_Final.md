# Entrega final FutManager

## Ejercicio 1

- Aplicacion full stack creada.
- Backend Spring Boot con CRUD de jugadores, equipos y cartas FUT.
- Frontend React con dashboard, formularios, listados, edicion y borrado.
- MySQL 8 mediante Docker Compose.
- Tests JUnit 5 ejecutables con Maven.
- Endpoint `/api/test-results`.
- Carpeta `.codex` incluida.
- README completo incluido.

## Ejercicio 2

Mejora del backend documentada en `docs/Mejora_Backend.md`: separacion de entidades y DTOs, mappers manuales y manejo global de errores.

## Ejercicio 3

Flujo front-back documentado en `docs/Flujo_Front_Back.md`: crear jugador desde React hasta MySQL.

## Ejercicio 4

- DTOs implementados en `backend/src/main/java/com/futmanager/dto/`.
- Mappers implementados en `backend/src/main/java/com/futmanager/mapper/`.
- Mapeo de datos documentado en `docs/Mapeo_Datos.md`.
- Explicacion de DTOs documentada en `docs/DTO.md`.

## Checklist de aceptacion

- `docker compose up -d` levanta MySQL.
- `cd backend && mvn clean test` ejecuta tests.
- `cd backend && mvn spring-boot:run` arranca backend en `8082`.
- `cd frontend && npm run dev` arranca React en `5174`.
- El frontend permite CRUD de jugadores, equipos y cartas.
- Los tests se muestran en el panel JUnit tras ejecutar Maven.
