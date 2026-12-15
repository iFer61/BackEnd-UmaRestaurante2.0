package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.models.cierre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.Optional;

public interface CierreRepository extends JpaRepository<cierre, Long> {
    Optional<cierre> findByFechaCierre(LocalDate fechaCierre);
}