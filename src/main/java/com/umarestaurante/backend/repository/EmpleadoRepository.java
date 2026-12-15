
package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.models.empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<empleado, Long> {
    Optional<empleado> findByPinAndActivoTrue(String pin);
}