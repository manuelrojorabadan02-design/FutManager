package com.futmanager.controller;

import com.futmanager.dto.JugadorRequestDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.service.JugadorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    @GetMapping
    public ResponseEntity<List<JugadorResponseDTO>> listar(
            @RequestParam(required = false) String posicion,
            @RequestParam(required = false) Integer mediaMin,
            @RequestParam(required = false) Long equipoId
    ) {
        return ResponseEntity.ok(jugadorService.listar(posicion, mediaMin, equipoId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JugadorResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(jugadorService.buscar(id));
    }

    @PostMapping
    public ResponseEntity<JugadorResponseDTO> crear(@Valid @RequestBody JugadorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jugadorService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JugadorResponseDTO> actualizar(@PathVariable Long id,
                                                        @Valid @RequestBody JugadorRequestDTO dto) {
        return ResponseEntity.ok(jugadorService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        jugadorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
