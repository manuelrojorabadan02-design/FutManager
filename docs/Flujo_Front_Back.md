# Flujo Frontend a Backend

Funcionalidad documentada: crear jugador desde React hasta MySQL.

1. El usuario rellena el formulario `PlayerForm.jsx` con nombre, posicion, media, atributos y equipo.
2. React ejecuta `createJugador()` desde `src/api/futmanagerApi.js`.
3. Se envia `POST /api/jugadores` con un `JugadorRequestDTO` en JSON.
4. `JugadorController` recibe el DTO y aplica `@Valid`.
5. `JugadorService` comprueba que el equipo indicado por `equipoId` existe.
6. `JugadorMapper` convierte el `JugadorRequestDTO` y el `Equipo` en una entidad `Jugador`.
7. `JugadorRepository` guarda la entidad en MySQL.
8. `JugadorMapper` convierte la entidad guardada en `JugadorResponseDTO`.
9. `JugadorController` responde `201 Created` con JSON.
10. React refresca jugadores, equipos y cartas mediante `loadAll()`.
11. El listado muestra la nueva carta visual del jugador.

## Diagrama textual

```text
React PlayerForm
-> createJugador()
-> POST /api/jugadores
-> JugadorController
-> JugadorRequestDTO
-> JugadorService
-> EquipoRepository.findById(equipoId)
-> JugadorMapper.toEntity()
-> JugadorRepository.save()
-> MySQL futmanager
-> JugadorMapper.toResponseDTO()
-> JSON al frontend
-> PlayerList y Dashboard actualizados
```
