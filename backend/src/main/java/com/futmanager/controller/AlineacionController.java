package com.futmanager.controller;

import com.futmanager.dto.AlineacionRequestDTO;
import com.futmanager.dto.AlineacionResponseDTO;
import com.futmanager.service.AlineacionService;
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

@RestController
@RequestMapping("/api")
public class AlineacionController {

    private final AlineacionService alineacionService;

    public AlineacionController(AlineacionService alineacionService) {
        this.alineacionService = alineacionService;
    }

    @GetMapping("/equipos/{equipoId}/alineacion")
    public ResponseEntity<AlineacionResponseDTO> buscarPorEquipo(@PathVariable Long equipoId) {
        return ResponseEntity.ok(alineacionService.buscarPorEquipo(equipoId));
    }

    @PostMapping("/alineaciones")
    public ResponseEntity<AlineacionResponseDTO> guardar(@Valid @RequestBody AlineacionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alineacionService.guardar(dto));
    }

    @PutMapping("/alineaciones/{id}")
    public ResponseEntity<AlineacionResponseDTO> actualizar(@PathVariable Long id,
                                                           @Valid @RequestBody AlineacionRequestDTO dto) {
        return ResponseEntity.ok(alineacionService.actualizar(id, dto));
    }

    @DeleteMapping("/alineaciones/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        alineacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
