package com.umarestaurante.backend.controller;

import com.umarestaurante.backend.model.Alergia;
import com.umarestaurante.backend.service.AlergiaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/alergias")
public class AlergiaController {

    private final AlergiaService alergiaService;

    public AlergiaController(AlergiaService alergiaService) {
        this.alergiaService = alergiaService;
    }

    @GetMapping
    public List<Alergia> verTodos() {
        return alergiaService.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alergia> traerUno(@PathVariable Long id) {
        return alergiaService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Alergia> guardar(@RequestBody Alergia alergia) {
        Alergia nuevaAlergia = alergiaService.guardar(alergia);
        return new ResponseEntity<>(nuevaAlergia, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alergia> editar(@PathVariable Long id, @RequestBody Alergia alergia) {
        return alergiaService.editar(id, alergia)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (alergiaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}