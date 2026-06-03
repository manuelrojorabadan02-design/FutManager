package com.futmanager.service;

import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
import com.futmanager.dto.JugadorRequestDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.exception.BadRequestException;
import com.futmanager.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class JugadorServiceTest {

    @Autowired
    private EquipoService equipoService;

    @Autowired
    private JugadorService jugadorService;

    @Test
    void deberiaGuardarJugadorCorrectamente() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Gala Test");
        JugadorRequestDTO request = jugadorValido(equipo.getId());

        // When
        JugadorResponseDTO guardado = jugadorService.crear(request);

        // Then
        assertAll(
                () -> assertNotNull(guardado.getId()),
                () -> assertEquals("Alex Vega", guardado.getNombre()),
                () -> assertEquals("MC", guardado.getPosicion()),
                () -> assertEquals(86, guardado.getMedia()),
                () -> assertEquals(equipo.getId(), guardado.getEquipoId()),
                () -> assertEquals("Gala Test", guardado.getEquipoNombre())
        );
    }

    @Test
    void deberiaBuscarJugadorPorId() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Buscar FC");
        JugadorResponseDTO guardado = jugadorService.crear(jugadorValido(equipo.getId()));

        // When
        JugadorResponseDTO encontrado = jugadorService.buscar(guardado.getId());

        // Then
        assertEquals(guardado.getId(), encontrado.getId());
        assertNotNull(encontrado.getEquipoNombre());
    }

    @Test
    void deberiaActualizarMediaJugador() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Update FC");
        JugadorResponseDTO guardado = jugadorService.crear(jugadorValido(equipo.getId()));
        JugadorRequestDTO update = jugadorValido(equipo.getId());
        update.setMedia(91);

        // When
        JugadorResponseDTO actualizado = jugadorService.actualizar(guardado.getId(), update);

        // Then
        assertEquals(91, actualizado.getMedia());
    }

    @Test
    void deberiaEliminarJugadorCorrectamente() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Delete FC");
        JugadorResponseDTO guardado = jugadorService.crear(jugadorValido(equipo.getId()));

        // When
        jugadorService.eliminar(guardado.getId());

        // Then
        assertThrows(ResourceNotFoundException.class, () -> jugadorService.buscar(guardado.getId()));
    }

    @Test
    void deberiaFiltrarJugadoresPorPosicion() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Filtro Posicion");
        JugadorRequestDTO mc = jugadorValido(equipo.getId());
        JugadorRequestDTO dc = jugadorValido(equipo.getId());
        dc.setNombre("Mario Cruz");
        dc.setPosicion("DC");
        jugadorService.crear(mc);
        jugadorService.crear(dc);

        // When
        List<JugadorResponseDTO> resultado = jugadorService.listar("MC", null, null);

        // Then
        assertTrue(resultado.stream().allMatch(jugador -> "MC".equalsIgnoreCase(jugador.getPosicion())));
        assertFalse(resultado.isEmpty());
    }

    @Test
    void deberiaFiltrarJugadoresPorMediaMinima() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Filtro Media");
        JugadorRequestDTO alto = jugadorValido(equipo.getId());
        JugadorRequestDTO bajo = jugadorValido(equipo.getId());
        alto.setNombre("Nico Soler");
        alto.setMedia(90);
        bajo.setNombre("Dani Torres");
        bajo.setMedia(70);
        jugadorService.crear(alto);
        jugadorService.crear(bajo);

        // When
        List<JugadorResponseDTO> resultado = jugadorService.listar(null, 85, null);

        // Then
        assertTrue(resultado.stream().allMatch(jugador -> jugador.getMedia() >= 85));
        assertTrue(resultado.stream().anyMatch(jugador -> "Nico Soler".equals(jugador.getNombre())));
        assertFalse(resultado.stream().anyMatch(jugador -> "Dani Torres".equals(jugador.getNombre())));
    }

    @Test
    void deberiaRechazarNombreVacio() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Nombre FC");
        JugadorRequestDTO request = jugadorValido(equipo.getId());
        request.setNombre(" ");

        // When / Then
        assertThrows(BadRequestException.class, () -> jugadorService.crear(request));
    }

    @Test
    void deberiaRechazarMediaMayorQue99() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Media Alta FC");
        JugadorRequestDTO request = jugadorValido(equipo.getId());
        request.setMedia(100);

        // When / Then
        assertThrows(BadRequestException.class, () -> jugadorService.crear(request));
    }

    @Test
    void deberiaRechazarMediaMenorQue1() {
        // Given
        EquipoResponseDTO equipo = crearEquipo("Media Baja FC");
        JugadorRequestDTO request = jugadorValido(equipo.getId());
        request.setMedia(0);

        // When / Then
        assertThrows(BadRequestException.class, () -> jugadorService.crear(request));
    }

    @Test
    void deberiaNoCrearJugadorConEquipoInexistente() {
        // Given
        JugadorRequestDTO request = jugadorValido(999999L);

        // When / Then
        assertThrows(ResourceNotFoundException.class, () -> jugadorService.crear(request));
    }

    private EquipoResponseDTO crearEquipo(String nombre) {
        EquipoRequestDTO request = new EquipoRequestDTO();
        request.setNombre(nombre);
        request.setLiga("Liga Test");
        request.setPais("Espana");
        request.setEstadio("Estadio Test");
        return equipoService.crear(request);
    }

    private JugadorRequestDTO jugadorValido(Long equipoId) {
        JugadorRequestDTO request = new JugadorRequestDTO();
        request.setNombre("Alex Vega");
        request.setPosicion("MC");
        request.setMedia(86);
        request.setRitmo(88);
        request.setTiro(79);
        request.setPase(90);
        request.setDefensa(72);
        request.setFisico(84);
        request.setEquipoId(equipoId);
        return request;
    }
}
