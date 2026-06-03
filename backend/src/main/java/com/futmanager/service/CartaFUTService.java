package com.futmanager.service;

import com.futmanager.dto.CartaFUTRequestDTO;
import com.futmanager.dto.CartaFUTResponseDTO;
import com.futmanager.entity.CartaFUT;
import com.futmanager.entity.Jugador;
import com.futmanager.exception.BadRequestException;
import com.futmanager.exception.ResourceNotFoundException;
import com.futmanager.mapper.CartaFUTMapper;
import com.futmanager.repository.CartaFUTRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CartaFUTService {

    private final CartaFUTRepository cartaFUTRepository;
    private final JugadorRepository jugadorRepository;
    private final CartaFUTMapper cartaFUTMapper;

    public CartaFUTService(CartaFUTRepository cartaFUTRepository, JugadorRepository jugadorRepository,
                           CartaFUTMapper cartaFUTMapper) {
        this.cartaFUTRepository = cartaFUTRepository;
        this.jugadorRepository = jugadorRepository;
        this.cartaFUTMapper = cartaFUTMapper;
    }

    @Transactional(readOnly = true)
    public List<CartaFUTResponseDTO> listar() {
        return cartaFUTRepository.findAll().stream()
                .map(cartaFUTMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public CartaFUTResponseDTO buscar(Long id) {
        return cartaFUTMapper.toResponseDTO(obtenerEntidad(id));
    }

    public CartaFUTResponseDTO crear(CartaFUTRequestDTO dto) {
        validar(dto);
        Jugador jugador = obtenerJugador(dto.getJugadorId());
        CartaFUT carta = cartaFUTMapper.toEntity(dto, jugador);
        return cartaFUTMapper.toResponseDTO(cartaFUTRepository.save(carta));
    }

    public CartaFUTResponseDTO actualizar(Long id, CartaFUTRequestDTO dto) {
        validar(dto);
        CartaFUT carta = obtenerEntidad(id);
        Jugador jugador = obtenerJugador(dto.getJugadorId());
        cartaFUTMapper.updateEntity(carta, dto, jugador);
        return cartaFUTMapper.toResponseDTO(cartaFUTRepository.save(carta));
    }

    public void eliminar(Long id) {
        CartaFUT carta = obtenerEntidad(id);
        cartaFUTRepository.delete(carta);
    }

    @Transactional(readOnly = true)
    protected CartaFUT obtenerEntidad(Long id) {
        return cartaFUTRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe la carta FUT con id " + id));
    }

    private Jugador obtenerJugador(Long jugadorId) {
        return jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el jugador con id " + jugadorId));
    }

    private void validar(CartaFUTRequestDTO dto) {
        validarTexto(dto.getRareza(), "rareza");
        validarTexto(dto.getColorVisual(), "colorVisual");
        validarTexto(dto.getEstiloCarta(), "estiloCarta");
        if (dto.getJugadorId() == null) {
            throw new BadRequestException("El jugador es obligatorio para crear carta FUT");
        }
        if (dto.getValoracion() < 1 || dto.getValoracion() > 99) {
            throw new BadRequestException("El campo valoracion debe estar entre 1 y 99");
        }
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new BadRequestException("El campo " + campo + " no puede estar vacio");
        }
    }
}
