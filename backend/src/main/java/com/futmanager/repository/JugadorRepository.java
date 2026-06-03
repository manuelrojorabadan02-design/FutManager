package com.futmanager.repository;

import com.futmanager.entity.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByEquipoId(Long equipoId);

    Optional<Jugador> findByNombreAndEquipoId(String nombre, Long equipoId);

    boolean existsByNombreAndEquipoId(String nombre, Long equipoId);

    @Query("""
            select j from Jugador j
            where (:posicion is null or lower(j.posicion) = lower(:posicion))
              and (:mediaMin is null or j.media >= :mediaMin)
              and (:equipoId is null or j.equipo.id = :equipoId)
            order by j.media desc, j.nombre asc
            """)
    List<Jugador> filtrar(
            @Param("posicion") String posicion,
            @Param("mediaMin") Integer mediaMin,
            @Param("equipoId") Long equipoId
    );
}
