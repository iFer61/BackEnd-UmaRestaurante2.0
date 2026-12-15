package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.model.ClienteAlergia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClienteAlergiaRepository extends JpaRepository<ClienteAlergia, Long> {
    List<ClienteAlergia> findByCliente_IdCliente(Long idCliente);
    boolean existsByCliente_IdClienteAndAlergia_IdAlergia(Long idCliente, Long idAlergia);
}