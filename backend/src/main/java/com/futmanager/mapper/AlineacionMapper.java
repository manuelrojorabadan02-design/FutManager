package com.futmanager.mapper;

import com.futmanager.dto.AlineacionResponseDTO;
import com.futmanager.dto.PosicionAlineacionResponseDTO;
import com.futmanager.entity.Alineacion;
import com.futmanager.entity.CartaFUT;
import com.futmanager.entity.Jugador;
import com.futmanager.entity.PosicionAlineacion;
import org.springframework.stereotype.Component;

@Component
public class AlineacionMapper {

    public AlineacionResponseDTO toResponseDTO(Alineacion alineacion) {
        AlineacionResponseDTO dto = new AlineacionResponseDTO();
        dto.setId(alineacion.getId());
        dto.setNombre(alineacion.getNombre());
        dto.setFormacion(alineacion.getFormacion());
        dto.setFechaCreacion(alineacion.getFechaCreacion());
        dto.setFechaActualizacion(alineacion.getFechaActualizacion());
        if (alineacion.getEquipo() != null) {
            dto.setEquipoId(alineacion.getEquipo().getId());
            dto.setEquipoNombre(alineacion.getEquipo().getNombre());
        }
        dto.setPosiciones(alineacion.getPosiciones().stream()
                .map(this::toPosicionResponseDTO)
                .toList());
        return dto;
    }

    public PosicionAlineacionResponseDTO toPosicionResponseDTO(PosicionAlineacion posicion) {
        PosicionAlineacionResponseDTO dto = new PosicionAlineacionResponseDTO();
        dto.setId(posicion.getId());
        dto.setSlot(posicion.getSlot());
        dto.setPosicion(posicion.getPosicion());
        dto.setX(posicion.getX());
        dto.setY(posicion.getY());
        dto.setTitular(posicion.isTitular());
        Jugador jugador = posicion.getJugador();
        if (jugador != null) {
            dto.setJugadorId(jugador.getId());
            dto.setJugadorNombre(jugador.getNombre());
            dto.setJugadorPosicion(jugador.getPosicion());
            dto.setDorsal(jugador.getDorsal());
            dto.setFotoUrl(jugador.getFotoUrl());
            CartaFUT carta = jugador.getCartas().stream()
                    .max((left, right) -> Integer.compare(left.getValoracion(), right.getValoracion()))
                    .orElse(null);
            if (carta != null) {
                dto.setCartaId(carta.getId());
                dto.setCartaRareza(carta.getRareza());
                dto.setCartaColorVisual(carta.getColorVisual());
                dto.setCartaValoracion(carta.getValoracion());
            }
        }
        return dto;
    }
}
