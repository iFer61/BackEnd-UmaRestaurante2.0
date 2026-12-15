package com.umarestaurante.backend.controller;

import com.umarestaurante.backend.model.ClienteAlergia;
import com.umarestaurante.backend.service.ClienteAlergiaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cliente-alergias")
public class ClienteAlergiaController {

    private final ClienteAlergiaService clienteAlergiaService;

    public ClienteAlergiaController(ClienteAlergiaService clienteAlergiaService) {
        this.clienteAlergiaService = clienteAlergiaService;
    }

    @GetMapping
    public List<ClienteAlergia> verTodos() {
        return clienteAlergiaService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteAlergia> traerUno(@PathVariable Long id) {
        return clienteAlergiaService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public List<ClienteAlergia> traerPorCliente(@PathVariable Long idCliente) {
        return clienteAlergiaService.traerPorCliente(idCliente);
    }

    @PostMapping
    public ResponseEntity<ClienteAlergia> guardar(@RequestBody ClienteAlergia clienteAlergia) {
        ClienteAlergia nuevaRelacion = clienteAlergiaService.guardar(clienteAlergia);
        return new ResponseEntity<>(nuevaRelacion, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteAlergia> editar(@PathVariable Long id, @RequestBody ClienteAlergia clienteAlergia) {
        return clienteAlergiaService.editar(id, clienteAlergia)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (clienteAlergiaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}