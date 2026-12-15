package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.models.logistica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LogisticaRepository extends JpaRepository<logistica, Long> {
    List<logistica> findByEstado(String estado);
}