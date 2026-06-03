package com.futmanager.service;

import com.futmanager.dto.CartaFUTRequestDTO;
import com.futmanager.dto.CartaFUTResponseDTO;
import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
import com.futmanager.dto.JugadorRequestDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CartaFUTServiceTest {

    @Autowired
    private CartaFUTService cartaFUTService;

    @Autowired
    private EquipoService equipoService;

    @Autowired
    private JugadorService jugadorService;

    @Test
    void deberiaCrearCartaFUTCorrectamente() {
        // Given
        JugadorResponseDTO jugador = crearJugador();
        CartaFUTRequestDTO request = cartaValida(jugador.getId());

        // When
        CartaFUTResponseDTO creada = cartaFUTService.crear(request);

        // Then
        assertAll(
                () -> assertNotNull(creada.getId()),
                () -> assertEquals("Oro", creada.getRareza()),
                () -> assertEquals(86, creada.getValoracion()),
                () -> assertEquals(jugador.getId(), creada.getJugadorId()),
                () -> assertEquals("Alex Vega", creada.getJugadorNombre())
        );
    }

    @Test
    void deberiaRechazarCartaConJugadorInexistente() {
        // Given
        CartaFUTRequestDTO request = cartaValida(999999L);

        // When / Then
        assertThrows(ResourceNotFoundException.class, () -> cartaFUTService.crear(request));
    }

    @Test
    void deberiaActualizarCartaFUT() {
        // Given
        JugadorResponseDTO jugador = crearJugador();
        CartaFUTResponseDTO creada = cartaFUTService.crear(cartaValida(jugador.getId()));
        CartaFUTRequestDTO update = cartaValida(jugador.getId());
        update.setRareza("Especial");
        update.setValoracion(90);

        // When
        CartaFUTResponseDTO actualizada = cartaFUTService.actualizar(creada.getId(), update);

        // Then
        assertEquals("Especial", actualizada.getRareza());
        assertEquals(90, actualizada.getValoracion());
    }

    @Test
    void deberiaEliminarCartaFUT() {
        // Given
        JugadorResponseDTO jugador = crearJugador();
        CartaFUTResponseDTO creada = cartaFUTService.crear(cartaValida(jugador.getId()));

        // When
        cartaFUTService.eliminar(creada.getId());

        // Then
        assertThrows(ResourceNotFoundException.class, () -> cartaFUTService.buscar(creada.getId()));
    }

    private JugadorResponseDTO crearJugador() {
        EquipoRequestDTO equipoRequest = new EquipoRequestDTO();
        equipoRequest.setNombre("Carta FC");
        equipoRequest.setLiga("Liga Test");
        equipoRequest.setPais("Espana");
        equipoRequest.setEstadio("Arena Test");
        EquipoResponseDTO equipo = equipoService.crear(equipoRequest);

        JugadorRequestDTO jugadorRequest = new JugadorRequestDTO();
        jugadorRequest.setNombre("Alex Vega");
        jugadorRequest.setPosicion("MC");
        jugadorRequest.setMedia(86);
        jugadorRequest.setRitmo(88);
        jugadorRequest.setTiro(79);
        jugadorRequest.setPase(90);
        jugadorRequest.setDefensa(72);
        jugadorRequest.setFisico(84);
        jugadorRequest.setEquipoId(equipo.getId());
        return jugadorService.crear(jugadorRequest);
    }

    private CartaFUTRequestDTO cartaValida(Long jugadorId) {
        CartaFUTRequestDTO request = new CartaFUTRequestDTO();
        request.setRareza("Oro");
        request.setColorVisual("dorado");
        request.setValoracion(86);
        request.setEstiloCarta("equilibrada");
        request.setJugadorId(jugadorId);
        return request;
    }
}
