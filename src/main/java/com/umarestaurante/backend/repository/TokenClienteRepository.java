package com.umarestaurante.backend.repository;

import com.umarestaurante.backend.model.TokenCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface TokenClienteRepository extends JpaRepository<TokenCliente, Long> {
    Optional<TokenCliente> findByCodigoOtpAndUsadoFalse(String codigoOtp);
    List<TokenCliente> findByCliente_IdCliente(Long idCliente);
}