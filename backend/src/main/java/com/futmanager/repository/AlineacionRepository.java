package com.futmanager.repository;

import com.futmanager.entity.Alineacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlineacionRepository extends JpaRepository<Alineacion, Long> {

    Optional<Alineacion> findByEquipoId(Long equipoId);
}
