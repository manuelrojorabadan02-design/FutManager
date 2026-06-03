# Mejora del backend

## Problema detectado

El backend inicial mezclaba DTOs de entrada y salida, usaba entidades con relaciones bidireccionales y no separaba de forma clara el contrato HTTP del modelo JPA.

## Por que era mejorable

Si un controller devuelve entidades directamente o DTOs demasiado parecidos a las entidades, pueden aparecer problemas:

- Recursividad entre `Equipo` y `Jugador`.
- Respuestas con datos innecesarios.
- Acoplamiento entre frontend y persistencia.
- Validaciones menos claras.

## Solucion aplicada

Se crearon DTOs separados para peticion y respuesta:

- `JugadorRequestDTO` y `JugadorResponseDTO`.
- `EquipoRequestDTO` y `EquipoResponseDTO`.
- `CartaFUTRequestDTO` y `CartaFUTResponseDTO`.

Tambien se anadieron mappers manuales y un `GlobalExceptionHandler` para devolver errores JSON claros.

## Mejora adicional aplicada

Se configuro `spring.jpa.open-in-view=false` para que el acceso a datos ocurra dentro de la capa service y sus transacciones. Esto evita consultas perezosas durante la serializacion HTTP y refuerza la separacion entre controller, service y repository.

## Mejora de alineaciones

Se anadio el modulo `Alineacion` con `PosicionAlineacion`, DTOs especificos, mapper manual y service propio. La parte importante no es solo el endpoint nuevo, sino la validacion de integridad antes de guardar:

- No permite jugadores repetidos en el once.
- No permite slots repetidos.
- Valida coordenadas del campo entre 0 y 100.
- Rechaza formaciones no soportadas.
- Comprueba que todos los jugadores pertenecen al equipo de la alineacion.

Esto mantiene limpio el modelo aunque el frontend permita mover jugadores visualmente con drag and drop.

## Archivos afectados

- `backend/src/main/java/com/futmanager/dto/`
- `backend/src/main/java/com/futmanager/mapper/`
- `backend/src/main/java/com/futmanager/service/`
- `backend/src/main/java/com/futmanager/controller/`
- `backend/src/main/java/com/futmanager/exception/`
- `backend/src/main/java/com/futmanager/entity/Alineacion.java`
- `backend/src/main/java/com/futmanager/entity/PosicionAlineacion.java`
- `backend/src/main/resources/application.properties`
- `backend/src/test/resources/application-test.properties`

## Justificacion academica

La mejora aplica arquitectura por capas. El controller solo trabaja con HTTP y DTOs, el service valida reglas de negocio, el mapper transforma datos y el repository persiste entidades. Esto facilita mantenimiento, pruebas y explicacion del flujo completo.
