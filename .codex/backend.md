# Backend

## Entidades

- `Equipo`: id, nombre, liga, pais, estadio, jugadores.
- `Jugador`: id, nombre, posicion, media, ritmo, tiro, pase, defensa, fisico, equipo.
- `CartaFUT`: id, rareza, colorVisual, valoracion, estiloCarta, jugador.

## Endpoints

- `/api/jugadores`
- `/api/equipos`
- `/api/cartas`
- `/api/test-results`

## Validaciones

- `@NotBlank` en textos obligatorios.
- `@NotNull` en IDs de relacion.
- `@Min(1)` y `@Max(99)` en medias y atributos.
- El service rechaza equipo o jugador inexistente.

## DTOs

DTOs separados para request y response en `com.futmanager.dto`.

## Mappers

Mapeo manual en:

- `JugadorMapper`
- `EquipoMapper`
- `CartaFUTMapper`
