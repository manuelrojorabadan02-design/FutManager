package com.futmanager.mapper;

import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
import com.futmanager.entity.Equipo;
import org.springframework.stereotype.Component;

@Component
public class EquipoMapper {

    public Equipo toEntity(EquipoRequestDTO dto) {
        Equipo equipo = new Equipo();
        updateEntity(equipo, dto);
        return equipo;
    }

    public void updateEntity(Equipo equipo, EquipoRequestDTO dto) {
        equipo.setNombre(dto.getNombre());
        equipo.setLiga(dto.getLiga());
        equipo.setPais(dto.getPais());
        equipo.setEstadio(dto.getEstadio());
        equipo.setImagenUrl(dto.getImagenUrl());
        equipo.setPartidosJugados(dto.getPartidosJugados());
        equipo.setVictorias(dto.getVictorias());
        equipo.setEmpates(dto.getEmpates());
        equipo.setDerrotas(dto.getDerrotas());
        equipo.setGolesFavor(dto.getGolesFavor());
        equipo.setGolesContra(dto.getGolesContra());
        equipo.setPuntos(dto.getPuntos());
        equipo.setValoracionMedia(dto.getValoracionMedia());
        equipo.setFormacionRecomendada(dto.getFormacionRecomendada());
    }

    public EquipoResponseDTO toResponseDTO(Equipo equipo) {
        EquipoResponseDTO dto = new EquipoResponseDTO();
        dto.setId(equipo.getId());
        dto.setNombre(equipo.getNombre());
        dto.setLiga(equipo.getLiga());
        dto.setPais(equipo.getPais());
        dto.setEstadio(equipo.getEstadio());
        dto.setImagenUrl(equipo.getImagenUrl());
        dto.setPartidosJugados(equipo.getPartidosJugados());
        dto.setVictorias(equipo.getVictorias());
        dto.setEmpates(equipo.getEmpates());
        dto.setDerrotas(equipo.getDerrotas());
        dto.setGolesFavor(equipo.getGolesFavor());
        dto.setGolesContra(equipo.getGolesContra());
        dto.setPuntos(equipo.getPuntos());
        dto.setValoracionMedia(equipo.getValoracionMedia());
        dto.setFormacionRecomendada(equipo.getFormacionRecomendada());
        dto.setTotalJugadores(equipo.getJugadores() == null ? 0 : equipo.getJugadores().size());
        return dto;
    }
}
