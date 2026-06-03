package com.futmanager.mapper;

import com.futmanager.dto.CartaFUTRequestDTO;
import com.futmanager.dto.CartaFUTResponseDTO;
import com.futmanager.entity.CartaFUT;
import com.futmanager.entity.Jugador;
import org.springframework.stereotype.Component;

@Component
public class CartaFUTMapper {

    public CartaFUT toEntity(CartaFUTRequestDTO dto, Jugador jugador) {
        CartaFUT carta = new CartaFUT();
        updateEntity(carta, dto, jugador);
        return carta;
    }

    public void updateEntity(CartaFUT carta, CartaFUTRequestDTO dto, Jugador jugador) {
        carta.setRareza(dto.getRareza());
        carta.setColorVisual(dto.getColorVisual());
        carta.setValoracion(dto.getValoracion());
        carta.setEstiloCarta(dto.getEstiloCarta());
        carta.setJugador(jugador);
    }

    public CartaFUTResponseDTO toResponseDTO(CartaFUT carta) {
        CartaFUTResponseDTO dto = new CartaFUTResponseDTO();
        dto.setId(carta.getId());
        dto.setRareza(carta.getRareza());
        dto.setColorVisual(carta.getColorVisual());
        dto.setValoracion(carta.getValoracion());
        dto.setEstiloCarta(carta.getEstiloCarta());
        if (carta.getJugador() != null) {
            dto.setJugadorId(carta.getJugador().getId());
            dto.setJugadorNombre(carta.getJugador().getNombre());
        }
        return dto;
    }
}
