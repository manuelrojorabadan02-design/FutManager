# FutManager Agents

## Orden de lectura

1. `contexto.md`
2. `arquitectura.md`
3. `backend.md`
4. `frontend.md`
5. `testing.md`
6. `docker.md`
7. `criterios-aceptacion.md`

## Prioridades

- Mantener Spring Boot, React, MySQL Docker y JUnit.
- No devolver entidades directamente desde controllers.
- Usar DTOs y mappers manuales.
- Mantener MySQL como base real y H2 solo para tests.
- No romper CRUD ni el endpoint `/api/test-results`.

## Reglas de trabajo

- Revisar el workspace antes de modificar.
- Mantener backend y frontend separados.
- Ejecutar `mvn clean test` tras cambios de backend.
- Ejecutar `npm run build` tras cambios de frontend.
