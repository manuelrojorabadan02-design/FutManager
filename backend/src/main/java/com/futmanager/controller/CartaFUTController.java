package com.futmanager.controller;

import com.futmanager.dto.CartaFUTRequestDTO;
import com.futmanager.dto.CartaFUTResponseDTO;
import com.futmanager.service.CartaFUTService;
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
@RequestMapping("/api/cartas")
public class CartaFUTController {

    private final CartaFUTService cartaFUTService;

    public CartaFUTController(CartaFUTService cartaFUTService) {
        this.cartaFUTService = cartaFUTService;
    }

    @GetMapping
    public ResponseEntity<List<CartaFUTResponseDTO>> listar() {
        return ResponseEntity.ok(cartaFUTService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartaFUTResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(cartaFUTService.buscar(id));
    }

    @PostMapping
    public ResponseEntity<CartaFUTResponseDTO> crear(@Valid @RequestBody CartaFUTRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cartaFUTService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartaFUTResponseDTO> actualizar(@PathVariable Long id,
                                                        @Valid @RequestBody CartaFUTRequestDTO dto) {
        return ResponseEntity.ok(cartaFUTService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cartaFUTService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
