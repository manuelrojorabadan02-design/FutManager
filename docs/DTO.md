# DTOs en FutManager

## Que es un DTO

Un DTO, Data Transfer Object, es una clase usada para transportar datos entre capas o entre cliente y servidor.

## Para que sirve

En FutManager se usa para separar lo que llega y sale por la API del modelo JPA que se guarda en base de datos.

## DTO frente a Entity

- Entity: representa tablas y relaciones de persistencia JPA.
- DTO: representa datos de entrada o salida HTTP.

Esta separacion evita recursividad infinita entre `Equipo` y `Jugador`, oculta detalles internos de persistencia y permite respuestas mas simples.

## DTOs del proyecto

- `JugadorRequestDTO`: `nombre`, `posicion`, `media`, `ritmo`, `tiro`, `pase`, `defensa`, `fisico`, `equipoId`.
- `JugadorResponseDTO`: los mismos datos de jugador mas `id`, `equipoId` y `equipoNombre`.
- `EquipoRequestDTO`: `nombre`, `liga`, `pais`, `estadio`.
- `EquipoResponseDTO`: datos de equipo mas `id` y `totalJugadores`.
- `CartaFUTRequestDTO`: `rareza`, `colorVisual`, `valoracion`, `estiloCarta`, `jugadorId`.
- `CartaFUTResponseDTO`: datos de carta mas `id`, `jugadorId` y `jugadorNombre`.

## Ejemplo JugadorRequestDTO

```json
{
  "nombre": "Alex Vega",
  "posicion": "MC",
  "media": 86,
  "ritmo": 88,
  "tiro": 79,
  "pase": 90,
  "defensa": 72,
  "fisico": 84,
  "equipoId": 1
}
```

## Ejemplo JugadorResponseDTO

```json
{
  "id": 1,
  "nombre": "Alex Vega",
  "posicion": "MC",
  "media": 86,
  "ritmo": 88,
  "tiro": 79,
  "pase": 90,
  "defensa": 72,
  "fisico": 84,
  "equipoId": 1,
  "equipoNombre": "Gala FC"
}
```

## Capturas

Las capturas no son obligatorias. Si se quieren anadir, se pueden tomar del formulario de jugadores y de la respuesta JSON en Postman o navegador.
