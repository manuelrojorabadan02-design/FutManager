package com.futmanager.controller;

import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.service.EquipoService;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService equipoService;
    private final JugadorService jugadorService;

    public EquipoController(EquipoService equipoService, JugadorService jugadorService) {
        this.equipoService = equipoService;
        this.jugadorService = jugadorService;
    }

    @GetMapping
    public ResponseEntity<List<EquipoResponseDTO>> listar() {
        return ResponseEntity.ok(equipoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipoResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(equipoService.buscar(id));
    }

    @PostMapping
    public ResponseEntity<EquipoResponseDTO> crear(@Valid @RequestBody EquipoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipoService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipoResponseDTO> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody EquipoRequestDTO dto) {
        return ResponseEntity.ok(equipoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        equipoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/jugadores")
    public ResponseEntity<List<JugadorResponseDTO>> jugadores(@PathVariable Long id) {
        return ResponseEntity.ok(jugadorService.listarPorEquipo(id));
    }
}
