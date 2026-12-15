package com.umarestaurante.backend.controller;

import com.umarestaurante.backend.model.TokenCliente;
import com.umarestaurante.backend.service.TokenClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tokens")
public class TokenClienteController {

    private final TokenClienteService tokenClienteService;

    public TokenClienteController(TokenClienteService tokenClienteService) {
        this.tokenClienteService = tokenClienteService;
    }

    @GetMapping
    public List<TokenCliente> verTodos() {
        return tokenClienteService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TokenCliente> traerUno(@PathVariable Long id) {
        return tokenClienteService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TokenCliente> guardar(@RequestBody TokenCliente token) {
        TokenCliente nuevoToken = tokenClienteService.guardar(token);
        return new ResponseEntity<>(nuevoToken, HttpStatus.CREATED);
    }

    @PostMapping("/validar/{codigoOtp}")
    public ResponseEntity<TokenCliente> validarOtp(@PathVariable String codigoOtp) {
        return tokenClienteService.validarYConsumirOtp(codigoOtp)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TokenCliente> editar(@PathVariable Long id, @RequestBody TokenCliente token) {
        return tokenClienteService.editar(id, token)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (tokenClienteService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}