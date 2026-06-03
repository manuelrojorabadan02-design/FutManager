package com.futmanager.repository;

import com.futmanager.entity.CartaFUT;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartaFUTRepository extends JpaRepository<CartaFUT, Long> {

    CartaFUT findFirstByJugadorIdOrderByValoracionDesc(Long jugadorId);
}
