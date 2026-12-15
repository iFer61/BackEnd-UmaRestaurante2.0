package com.umarestaurante.backend.service;

import com.umarestaurante.backend.model.TokenCliente;
import com.umarestaurante.backend.repository.ClienteRepository;
import com.umarestaurante.backend.repository.TokenClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TokenClienteService {

    private final TokenClienteRepository tokenClienteRepository;
    private final ClienteRepository clienteRepository;

    public TokenClienteService(TokenClienteRepository tokenClienteRepository, ClienteRepository clienteRepository) {
        this.tokenClienteRepository = tokenClienteRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<TokenCliente> traerTodos() {
        return tokenClienteRepository.findAll();
    }

    public Optional<TokenCliente> traerUno(Long id) {
        return tokenClienteRepository.findById(id);
    }

    @Transactional
    public TokenCliente guardar(TokenCliente token) {
        if (token.getCliente() != null && token.getCliente().getIdCliente() != null) {
            clienteRepository.findById(token.getCliente().getIdCliente())
                    .ifPresent(token::setCliente);
        }
        if (token.getUsado() == null) {
            token.setUsado(false);
        }
        return tokenClienteRepository.save(token);
    }

    @Transactional
    public Optional<TokenCliente> editar(Long id, TokenCliente tokenActualizado) {
        return tokenClienteRepository.findById(id)
                .map(tokenExiste -> {
                    tokenExiste.setCodigoOtp(tokenActualizado.getCodigoOtp());
                    tokenExiste.setFechaExpiracion(tokenActualizado.getFechaExpiracion());
                    tokenExiste.setUsado(tokenActualizado.getUsado());
                    return tokenClienteRepository.save(tokenExiste);
                });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (tokenClienteRepository.existsById(id)) {
            tokenClienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Validar código OTP vigente y marcarlo como usado
    @Transactional
    public Optional<TokenCliente> validarYConsumirOtp(String codigoOtp) {
        return tokenClienteRepository.findByCodigoOtpAndUsadoFalse(codigoOtp)
                .filter(token -> token.getFechaExpiracion().isAfter(LocalDateTime.now()))
                .map(tokenValido -> {
                    tokenValido.setUsado(true);
                    return tokenClienteRepository.save(tokenValido);
                });
    }
}