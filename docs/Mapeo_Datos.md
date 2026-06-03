# Mapeo de datos

## Que es el mapeo

El mapeo de datos es la transformacion entre objetos de distintas capas. En FutManager se transforma entre DTOs y entidades JPA.

## Que hace un mapper

Un mapper copia datos de forma controlada:

- De `RequestDTO` a `Entity` para guardar o actualizar.
- De `Entity` a `ResponseDTO` para responder al frontend.

Los mappers son manuales para que el proyecto sea sencillo de seguir.

## Flujo Entity y DTO

```mermaid
flowchart TD
    A[React Formulario] --> B[Controller]
    B --> C[RequestDTO]
    C --> D[Mapper]
    D --> E[Entity]
    E --> F[Service]
    F --> G[Repository]
    G --> H[MySQL]
    H --> I[Entity guardada]
    I --> J[Mapper]
    J --> K[ResponseDTO]
    K --> L[React]
```

## Ejemplo

`JugadorMapper` recibe un `JugadorRequestDTO` y un `Equipo` ya validado por el service. Con esos datos crea un `Jugador`. Despues convierte el `Jugador` guardado en `JugadorResponseDTO`, incluyendo `equipoId` y `equipoNombre`.

## Regla aplicada

El mapper no decide si existe un equipo o un jugador. Esa validacion pertenece al service.

## Relacion CartaFUT y Jugador

Se eligio `ManyToOne` para `CartaFUT -> Jugador`. Esta decision permite que un mismo jugador pueda tener varias cartas visuales, por ejemplo una carta oro y una carta especial, sin imponer una restriccion unica en base de datos. La regla importante se mantiene en el service: no se crea ninguna carta si el `jugadorId` no existe.
