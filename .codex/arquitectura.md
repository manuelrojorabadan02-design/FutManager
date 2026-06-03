# Arquitectura

```text
React
-> Fetch API
-> Spring Boot Controller
-> DTO
-> Service
-> Mapper
-> Entity
-> Repository
-> MySQL
```

## Capas backend

- Controller: endpoints HTTP y `ResponseEntity`.
- DTO: contrato de entrada y salida.
- Service: reglas de negocio y comprobacion de existencia.
- Mapper: transformacion DTO y Entity.
- Repository: acceso a datos con Spring Data JPA.
- Entity: modelo persistente JPA.
- Exception: errores JSON globales.
- testresults: lectura de reportes Surefire.

## Relaciones

- `Equipo` tiene muchos `Jugador`.
- `Jugador` pertenece a un `Equipo`.
- `CartaFUT` pertenece a un `Jugador` con `ManyToOne`.
