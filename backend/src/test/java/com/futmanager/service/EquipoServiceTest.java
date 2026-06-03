package com.futmanager.service;

import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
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
class EquipoServiceTest {

    @Autowired
    private EquipoService equipoService;

    @Test
    void deberiaCrearEquipoCorrectamente() {
        // Given
        EquipoRequestDTO request = equipoValido("Gala FC");

        // When
        EquipoResponseDTO creado = equipoService.crear(request);

        // Then
        assertAll(
                () -> assertNotNull(creado.getId()),
                () -> assertEquals("Gala FC", creado.getNombre()),
                () -> assertEquals("Liga Norte", creado.getLiga()),
                () -> assertEquals("Espana", creado.getPais())
        );
    }

    @Test
    void deberiaBuscarEquipoPorId() {
        // Given
        EquipoResponseDTO creado = equipoService.crear(equipoValido("Nova United"));

        // When
        EquipoResponseDTO encontrado = equipoService.buscar(creado.getId());

        // Then
        assertEquals(creado.getId(), encontrado.getId());
        assertEquals("Nova United", encontrado.getNombre());
    }

    @Test
    void deberiaActualizarEquipo() {
        // Given
        EquipoResponseDTO creado = equipoService.crear(equipoValido("Inicial FC"));
        EquipoRequestDTO update = equipoValido("Actualizado FC");
        update.setEstadio("Arena Nueva");

        // When
        EquipoResponseDTO actualizado = equipoService.actualizar(creado.getId(), update);

        // Then
        assertEquals("Actualizado FC", actualizado.getNombre());
        assertEquals("Arena Nueva", actualizado.getEstadio());
    }

    @Test
    void deberiaEliminarEquipo() {
        // Given
        EquipoResponseDTO creado = equipoService.crear(equipoValido("Eliminar FC"));

        // When
        equipoService.eliminar(creado.getId());

        // Then
        assertThrows(ResourceNotFoundException.class, () -> equipoService.buscar(creado.getId()));
    }

    private EquipoRequestDTO equipoValido(String nombre) {
        EquipoRequestDTO request = new EquipoRequestDTO();
        request.setNombre(nombre);
        request.setLiga("Liga Norte");
        request.setPais("Espana");
        request.setEstadio("Estadio Test");
        return request;
    }
}
