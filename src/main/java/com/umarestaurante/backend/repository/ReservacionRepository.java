package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.model.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Long> {
    List<Reservacion> findByCliente_IdCliente(Long idCliente);
    List<Reservacion> findByEstado(String estado);
}