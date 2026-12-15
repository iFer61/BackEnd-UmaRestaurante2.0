package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.models.alergenos;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlergenosRepository extends JpaRepository<alergenos, Long> {
    List<alergenos> findByProductoId(Long productoId);
}