# Testing

## Comando

```bash
cd backend
mvn clean test
```

## Tests obligatorios

Jugador:

- `deberiaGuardarJugadorCorrectamente`
- `deberiaBuscarJugadorPorId`
- `deberiaActualizarMediaJugador`
- `deberiaEliminarJugadorCorrectamente`
- `deberiaFiltrarJugadoresPorPosicion`
- `deberiaFiltrarJugadoresPorMediaMinima`
- `deberiaRechazarNombreVacio`
- `deberiaRechazarMediaMayorQue99`
- `deberiaRechazarMediaMenorQue1`
- `deberiaNoCrearJugadorConEquipoInexistente`

Equipo:

- `deberiaCrearEquipoCorrectamente`
- `deberiaBuscarEquipoPorId`
- `deberiaActualizarEquipo`
- `deberiaEliminarEquipo`

CartaFUT:

- `deberiaCrearCartaFUTCorrectamente`
- `deberiaRechazarCartaConJugadorInexistente`
- `deberiaActualizarCartaFUT`
- `deberiaEliminarCartaFUT`

## Assertions

Usar `assertEquals`, `assertNotNull`, `assertTrue`, `assertFalse`, `assertThrows` y `assertAll`.
