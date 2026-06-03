package com.futmanager.service;

import com.futmanager.dto.EquipoRequestDTO;
import com.futmanager.dto.EquipoResponseDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.exception.BadRequestException;
import com.futmanager.exception.ResourceNotFoundException;
import com.futmanager.mapper.EquipoMapper;
import com.futmanager.repository.EquipoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final EquipoMapper equipoMapper;

    public EquipoService(EquipoRepository equipoRepository, EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    @Transactional(readOnly = true)
    public List<EquipoResponseDTO> listar() {
        return equipoRepository.findAll().stream()
                .map(equipoMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public EquipoResponseDTO buscar(Long id) {
        return equipoMapper.toResponseDTO(obtenerEntidad(id));
    }

    @Transactional(readOnly = true)
    public Equipo obtenerEntidad(Long id) {
        return equipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el equipo con id " + id));
    }

    public EquipoResponseDTO crear(EquipoRequestDTO dto) {
        validar(dto);
        Equipo equipo = equipoMapper.toEntity(dto);
        return equipoMapper.toResponseDTO(equipoRepository.save(equipo));
    }

    public EquipoResponseDTO actualizar(Long id, EquipoRequestDTO dto) {
        validar(dto);
        Equipo equipo = obtenerEntidad(id);
        equipoMapper.updateEntity(equipo, dto);
        return equipoMapper.toResponseDTO(equipoRepository.save(equipo));
    }

    public void eliminar(Long id) {
        Equipo equipo = obtenerEntidad(id);
        equipoRepository.delete(equipo);
    }

    private void validar(EquipoRequestDTO dto) {
        validarTexto(dto.getNombre(), "nombre");
        validarTexto(dto.getLiga(), "liga");
        validarTexto(dto.getPais(), "pais");
        validarNoNegativo(dto.getPartidosJugados(), "partidosJugados");
        validarNoNegativo(dto.getVictorias(), "victorias");
        validarNoNegativo(dto.getEmpates(), "empates");
        validarNoNegativo(dto.getDerrotas(), "derrotas");
        validarNoNegativo(dto.getGolesFavor(), "golesFavor");
        validarNoNegativo(dto.getGolesContra(), "golesContra");
        validarNoNegativo(dto.getPuntos(), "puntos");
        validarValoracion(dto.getValoracionMedia(), "valoracionMedia");
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new BadRequestException("El campo " + campo + " no puede estar vacio");
        }
    }

    private void validarNoNegativo(Integer valor, String campo) {
        if (valor != null && valor < 0) {
            throw new BadRequestException("El campo " + campo + " no puede ser negativo");
        }
    }

    private void validarValoracion(Integer valor, String campo) {
        if (valor != null && (valor < 1 || valor > 99)) {
            throw new BadRequestException("El campo " + campo + " debe estar entre 1 y 99");
        }
    }
}
