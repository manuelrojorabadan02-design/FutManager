package com.futmanager.service;

import com.futmanager.dto.AlineacionRequestDTO;
import com.futmanager.dto.AlineacionResponseDTO;
import com.futmanager.dto.PosicionAlineacionRequestDTO;
import com.futmanager.entity.Alineacion;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.entity.PosicionAlineacion;
import com.futmanager.exception.BadRequestException;
import com.futmanager.exception.ResourceNotFoundException;
import com.futmanager.mapper.AlineacionMapper;
import com.futmanager.repository.AlineacionRepository;
import com.futmanager.repository.EquipoRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class AlineacionService {

    private static final Set<String> FORMACIONES_VALIDAS = Set.of("4-4-2", "4-3-3", "3-5-2", "4-2-3-1");

    private final AlineacionRepository alineacionRepository;
    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;
    private final AlineacionMapper alineacionMapper;

    public AlineacionService(AlineacionRepository alineacionRepository, EquipoRepository equipoRepository,
                             JugadorRepository jugadorRepository, AlineacionMapper alineacionMapper) {
        this.alineacionRepository = alineacionRepository;
        this.equipoRepository = equipoRepository;
        this.jugadorRepository = jugadorRepository;
        this.alineacionMapper = alineacionMapper;
    }

    @Transactional(readOnly = true)
    public AlineacionResponseDTO buscarPorEquipo(Long equipoId) {
        Equipo equipo = obtenerEquipo(equipoId);
        return alineacionRepository.findByEquipoId(equipoId)
                .map(alineacionMapper::toResponseDTO)
                .orElseGet(() -> alineacionVacia(equipo));
    }

    public AlineacionResponseDTO guardar(AlineacionRequestDTO dto) {
        validar(dto);
        Equipo equipo = obtenerEquipo(dto.getEquipoId());
        Alineacion alineacion = alineacionRepository.findByEquipoId(dto.getEquipoId()).orElseGet(Alineacion::new);
        if (alineacion.getId() == null) {
            alineacion.setFechaCreacion(LocalDateTime.now());
        }
        aplicarCambios(alineacion, equipo, dto);
        return alineacionMapper.toResponseDTO(alineacionRepository.save(alineacion));
    }

    public AlineacionResponseDTO actualizar(Long id, AlineacionRequestDTO dto) {
        validar(dto);
        Alineacion alineacion = obtenerEntidad(id);
        Equipo equipo = obtenerEquipo(dto.getEquipoId());
        if (!alineacion.getEquipo().getId().equals(equipo.getId())) {
            throw new BadRequestException("No se puede cambiar el equipo de una alineacion existente");
        }
        aplicarCambios(alineacion, equipo, dto);
        return alineacionMapper.toResponseDTO(alineacionRepository.save(alineacion));
    }

    public void eliminar(Long id) {
        alineacionRepository.delete(obtenerEntidad(id));
    }

    private void aplicarCambios(Alineacion alineacion, Equipo equipo, AlineacionRequestDTO dto) {
        alineacion.setEquipo(equipo);
        alineacion.setNombre(dto.getNombre().trim());
        alineacion.setFormacion(dto.getFormacion().trim());
        alineacion.setFechaActualizacion(LocalDateTime.now());
        alineacion.getPosiciones().clear();

        if (dto.getPosiciones() == null) {
            return;
        }

        dto.getPosiciones().forEach(posicionDto -> {
            Jugador jugador = obtenerJugadorDelEquipo(posicionDto.getJugadorId(), equipo.getId());
            PosicionAlineacion posicion = new PosicionAlineacion();
            posicion.setJugador(jugador);
            posicion.setSlot(posicionDto.getSlot().trim());
            posicion.setPosicion(posicionDto.getPosicion().trim());
            posicion.setX(posicionDto.getX());
            posicion.setY(posicionDto.getY());
            posicion.setTitular(posicionDto.isTitular());
            alineacion.addPosicion(posicion);
        });
    }

    private void validar(AlineacionRequestDTO dto) {
        if (dto.getEquipoId() == null) {
            throw new BadRequestException("El equipo es obligatorio para guardar una alineacion");
        }
        validarTexto(dto.getNombre(), "nombre");
        validarTexto(dto.getFormacion(), "formacion");
        String formacion = dto.getFormacion().trim();
        if (!FORMACIONES_VALIDAS.contains(formacion)) {
            throw new BadRequestException("La formacion debe ser una de: " + String.join(", ", FORMACIONES_VALIDAS));
        }

        List<PosicionAlineacionRequestDTO> posiciones = dto.getPosiciones() == null ? List.of() : dto.getPosiciones();
        Set<Long> jugadores = new HashSet<>();
        Set<String> slots = new HashSet<>();
        for (PosicionAlineacionRequestDTO posicion : posiciones) {
            if (posicion.getJugadorId() == null) {
                throw new BadRequestException("Todas las posiciones deben tener jugador");
            }
            validarTexto(posicion.getSlot(), "slot");
            validarTexto(posicion.getPosicion(), "posicion");
            if (posicion.getX() < 0 || posicion.getX() > 100 || posicion.getY() < 0 || posicion.getY() > 100) {
                throw new BadRequestException("Las coordenadas de alineacion deben estar entre 0 y 100");
            }
            if (!jugadores.add(posicion.getJugadorId())) {
                throw new BadRequestException("Un jugador no puede aparecer dos veces en la alineacion");
            }
            if (!slots.add(posicion.getSlot().trim())) {
                throw new BadRequestException("Un slot de campo no puede repetirse");
            }
        }
    }

    private Alineacion obtenerEntidad(Long id) {
        return alineacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe la alineacion con id " + id));
    }

    private Equipo obtenerEquipo(Long equipoId) {
        return equipoRepository.findById(equipoId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el equipo con id " + equipoId));
    }

    private Jugador obtenerJugadorDelEquipo(Long jugadorId, Long equipoId) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el jugador con id " + jugadorId));
        if (jugador.getEquipo() == null || !jugador.getEquipo().getId().equals(equipoId)) {
            throw new BadRequestException("El jugador " + jugador.getNombre() + " no pertenece al equipo seleccionado");
        }
        return jugador;
    }

    private AlineacionResponseDTO alineacionVacia(Equipo equipo) {
        AlineacionResponseDTO dto = new AlineacionResponseDTO();
        dto.setEquipoId(equipo.getId());
        dto.setEquipoNombre(equipo.getNombre());
        dto.setNombre("Alineacion " + equipo.getNombre());
        dto.setFormacion(equipo.getFormacionRecomendada() == null ? "4-3-3" : equipo.getFormacionRecomendada());
        dto.setPosiciones(List.of());
        return dto;
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new BadRequestException("El campo " + campo + " no puede estar vacio");
        }
    }
}
