package com.umarestaurante.backend.controller;

import com.umarestaurante.backend.model.Reservacion;
import com.umarestaurante.backend.service.ReservacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservaciones")
public class ReservacionController {

    private final ReservacionService reservacionService;

    public ReservacionController(ReservacionService reservacionService) {
        this.reservacionService = reservacionService;
    }

    @GetMapping
    public List<Reservacion> verTodos() {
        return reservacionService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservacion> traerUno(@PathVariable Long id) {
        return reservacionService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public List<Reservacion> traerPorCliente(@PathVariable Long idCliente) {
        return reservacionService.traerPorCliente(idCliente);
    }

    @PostMapping
    public ResponseEntity<Reservacion> guardar(@RequestBody Reservacion reservacion) {
        Reservacion nuevaReserva = reservacionService.guardar(reservacion);
        return new ResponseEntity<>(nuevaReserva, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservacion> editar(@PathVariable Long id, @RequestBody Reservacion reservacion) {
        return reservacionService.editar(id, reservacion)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (reservacionService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}