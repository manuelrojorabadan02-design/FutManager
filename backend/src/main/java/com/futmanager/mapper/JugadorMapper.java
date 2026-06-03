package com.futmanager.mapper;

import com.futmanager.dto.JugadorRequestDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import org.springframework.stereotype.Component;

@Component
public class JugadorMapper {

    public Jugador toEntity(JugadorRequestDTO dto, Equipo equipo) {
        Jugador jugador = new Jugador();
        updateEntity(jugador, dto, equipo);
        return jugador;
    }

    public void updateEntity(Jugador jugador, JugadorRequestDTO dto, Equipo equipo) {
        jugador.setNombre(dto.getNombre());
        jugador.setPosicion(dto.getPosicion());
        jugador.setMedia(dto.getMedia());
        jugador.setRitmo(dto.getRitmo());
        jugador.setTiro(dto.getTiro());
        jugador.setPase(dto.getPase());
        jugador.setRegate(dto.getRegate());
        jugador.setDefensa(dto.getDefensa());
        jugador.setFisico(dto.getFisico());
        jugador.setEdad(dto.getEdad());
        jugador.setNacionalidad(dto.getNacionalidad());
        jugador.setFotoUrl(dto.getFotoUrl());
        jugador.setPieDominante(dto.getPieDominante());
        jugador.setAlturaCm(dto.getAlturaCm());
        jugador.setDorsal(dto.getDorsal());
        jugador.setEquipo(equipo);
    }

    public JugadorResponseDTO toResponseDTO(Jugador jugador) {
        JugadorResponseDTO dto = new JugadorResponseDTO();
        dto.setId(jugador.getId());
        dto.setNombre(jugador.getNombre());
        dto.setPosicion(jugador.getPosicion());
        dto.setMedia(jugador.getMedia());
        dto.setRitmo(jugador.getRitmo());
        dto.setTiro(jugador.getTiro());
        dto.setPase(jugador.getPase());
        dto.setRegate(jugador.getRegate());
        dto.setDefensa(jugador.getDefensa());
        dto.setFisico(jugador.getFisico());
        dto.setEdad(jugador.getEdad());
        dto.setNacionalidad(jugador.getNacionalidad());
        dto.setFotoUrl(jugador.getFotoUrl());
        dto.setPieDominante(jugador.getPieDominante());
        dto.setAlturaCm(jugador.getAlturaCm());
        dto.setDorsal(jugador.getDorsal());
        if (jugador.getEquipo() != null) {
            dto.setEquipoId(jugador.getEquipo().getId());
            dto.setEquipoNombre(jugador.getEquipo().getNombre());
        }
        return dto;
    }
}
