package com.futmanager.service;

import com.futmanager.dto.JugadorRequestDTO;
import com.futmanager.dto.JugadorResponseDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.exception.BadRequestException;
import com.futmanager.exception.ResourceNotFoundException;
import com.futmanager.mapper.JugadorMapper;
import com.futmanager.repository.EquipoRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class JugadorService {

    private final JugadorRepository jugadorRepository;
    private final EquipoRepository equipoRepository;
    private final JugadorMapper jugadorMapper;

    public JugadorService(JugadorRepository jugadorRepository, EquipoRepository equipoRepository,
                          JugadorMapper jugadorMapper) {
        this.jugadorRepository = jugadorRepository;
        this.equipoRepository = equipoRepository;
        this.jugadorMapper = jugadorMapper;
    }

    @Transactional(readOnly = true)
    public List<JugadorResponseDTO> listar(String posicion, Integer mediaMin, Long equipoId) {
        String posicionFiltrada = posicion == null || posicion.isBlank() ? null : posicion.trim();
        return jugadorRepository.filtrar(posicionFiltrada, mediaMin, equipoId)
                .stream()
                .map(jugadorMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<JugadorResponseDTO> listarPorEquipo(Long equipoId) {
        if (!equipoRepository.existsById(equipoId)) {
            throw new ResourceNotFoundException("No existe el equipo con id " + equipoId);
        }
        return jugadorRepository.findByEquipoId(equipoId)
                .stream()
                .map(jugadorMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public JugadorResponseDTO buscar(Long id) {
        return jugadorMapper.toResponseDTO(obtenerEntidad(id));
    }

    @Transactional(readOnly = true)
    public Jugador obtenerEntidad(Long id) {
        return jugadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el jugador con id " + id));
    }

    public JugadorResponseDTO crear(JugadorRequestDTO dto) {
        validar(dto);
        Equipo equipo = obtenerEquipo(dto.getEquipoId());
        Jugador jugador = jugadorMapper.toEntity(dto, equipo);
        return jugadorMapper.toResponseDTO(jugadorRepository.save(jugador));
    }

    public JugadorResponseDTO actualizar(Long id, JugadorRequestDTO dto) {
        validar(dto);
        Jugador jugador = obtenerEntidad(id);
        Equipo equipo = obtenerEquipo(dto.getEquipoId());
        jugadorMapper.updateEntity(jugador, dto, equipo);
        return jugadorMapper.toResponseDTO(jugadorRepository.save(jugador));
    }

    public void eliminar(Long id) {
        Jugador jugador = obtenerEntidad(id);
        jugadorRepository.delete(jugador);
    }

    private Equipo obtenerEquipo(Long equipoId) {
        return equipoRepository.findById(equipoId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el equipo con id " + equipoId));
    }

    private void validar(JugadorRequestDTO dto) {
        validarTexto(dto.getNombre(), "nombre");
        validarTexto(dto.getPosicion(), "posicion");
        if (dto.getEquipoId() == null) {
            throw new BadRequestException("El equipo es obligatorio para crear jugador");
        }
        validarRango("media", dto.getMedia());
        validarRango("ritmo", dto.getRitmo());
        validarRango("tiro", dto.getTiro());
        validarRango("pase", dto.getPase());
        validarRangoOpcional("regate", dto.getRegate());
        validarRango("defensa", dto.getDefensa());
        validarRango("fisico", dto.getFisico());
        validarNoNegativo(dto.getEdad(), "edad");
        validarNoNegativo(dto.getAlturaCm(), "alturaCm");
        validarNoNegativo(dto.getDorsal(), "dorsal");
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new BadRequestException("El campo " + campo + " no puede estar vacio");
        }
    }

    private void validarRango(String campo, int valor) {
        if (valor < 1 || valor > 99) {
            throw new BadRequestException("El campo " + campo + " debe estar entre 1 y 99");
        }
    }

    private void validarRangoOpcional(String campo, Integer valor) {
        if (valor != null && (valor < 1 || valor > 99)) {
            throw new BadRequestException("El campo " + campo + " debe estar entre 1 y 99");
        }
    }

    private void validarNoNegativo(Integer valor, String campo) {
        if (valor != null && valor < 0) {
            throw new BadRequestException("El campo " + campo + " no puede ser negativo");
        }
    }
}
