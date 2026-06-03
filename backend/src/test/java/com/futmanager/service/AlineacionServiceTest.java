package com.futmanager.service;

import com.futmanager.dto.AlineacionRequestDTO;
import com.futmanager.dto.AlineacionResponseDTO;
import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
import com.futmanager.dto.JugadorRequestDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.dto.PosicionAlineacionRequestDTO;
import com.futmanager.exception.BadRequestException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class AlineacionServiceTest {

    @Autowired
    private EquipoService equipoService;

    @Autowired
    private JugadorService jugadorService;

    @Autowired
    private AlineacionService alineacionService;

    @Test
    void deberiaGuardarAlineacionConPosicionesValidas() {
        EquipoResponseDTO equipo = crearEquipo("Once Test");
        JugadorResponseDTO portero = crearJugador("Portero Test", "POR", equipo.getId());
        JugadorResponseDTO delantero = crearJugador("Delantero Test", "DC", equipo.getId());
        AlineacionRequestDTO request = alineacion(equipo.getId(), List.of(
                posicion(portero.getId(), "POR", "POR", 50, 88),
                posicion(delantero.getId(), "DC", "DC", 50, 20)
        ));

        AlineacionResponseDTO guardada = alineacionService.guardar(request);

        assertNotNull(guardada.getId());
        assertEquals(equipo.getId(), guardada.getEquipoId());
        assertEquals("4-3-3", guardada.getFormacion());
        assertEquals(2, guardada.getPosiciones().size());
    }

    @Test
    void deberiaRechazarJugadorDuplicadoEnAlineacion() {
        EquipoResponseDTO equipo = crearEquipo("Duplicado Test");
        JugadorResponseDTO jugador = crearJugador("Alex Duplicado", "MC", equipo.getId());
        AlineacionRequestDTO request = alineacion(equipo.getId(), List.of(
                posicion(jugador.getId(), "MC-1", "MC", 35, 52),
                posicion(jugador.getId(), "MC-2", "MC", 65, 52)
        ));

        assertThrows(BadRequestException.class, () -> alineacionService.guardar(request));
    }

    @Test
    void deberiaRechazarJugadorDeOtroEquipo() {
        EquipoResponseDTO equipo = crearEquipo("Equipo Local");
        EquipoResponseDTO otroEquipo = crearEquipo("Equipo Rival");
        JugadorResponseDTO rival = crearJugador("Rival Fuera", "DC", otroEquipo.getId());
        AlineacionRequestDTO request = alineacion(equipo.getId(), List.of(
                posicion(rival.getId(), "DC", "DC", 50, 20)
        ));

        assertThrows(BadRequestException.class, () -> alineacionService.guardar(request));
    }

    private EquipoResponseDTO crearEquipo(String nombre) {
        EquipoRequestDTO request = new EquipoRequestDTO();
        request.setNombre(nombre);
        request.setLiga("Liga Test");
        request.setPais("Espana");
        request.setEstadio("Estadio Test");
        request.setFormacionRecomendada("4-3-3");
        return equipoService.crear(request);
    }

    private JugadorResponseDTO crearJugador(String nombre, String posicion, Long equipoId) {
        JugadorRequestDTO request = new JugadorRequestDTO();
        request.setNombre(nombre);
        request.setPosicion(posicion);
        request.setMedia(84);
        request.setRitmo(82);
        request.setTiro(80);
        request.setPase(81);
        request.setRegate(83);
        request.setDefensa(70);
        request.setFisico(78);
        request.setEquipoId(equipoId);
        return jugadorService.crear(request);
    }

    private AlineacionRequestDTO alineacion(Long equipoId, List<PosicionAlineacionRequestDTO> posiciones) {
        AlineacionRequestDTO request = new AlineacionRequestDTO();
        request.setEquipoId(equipoId);
        request.setNombre("Once inicial");
        request.setFormacion("4-3-3");
        request.setPosiciones(posiciones);
        return request;
    }

    private PosicionAlineacionRequestDTO posicion(Long jugadorId, String slot, String posicion, int x, int y) {
        PosicionAlineacionRequestDTO request = new PosicionAlineacionRequestDTO();
        request.setJugadorId(jugadorId);
        request.setSlot(slot);
        request.setPosicion(posicion);
        request.setX(x);
        request.setY(y);
        request.setTitular(true);
        return request;
    }
}
