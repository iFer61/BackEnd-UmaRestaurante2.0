package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.model.Alergia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AlergiaRepository extends JpaRepository<Alergia, Long> {
    Optional<Alergia> findByNombreIgnoreCase(String nombre);
}