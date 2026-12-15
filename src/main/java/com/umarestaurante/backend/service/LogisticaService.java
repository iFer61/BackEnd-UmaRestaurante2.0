package com.umarestaurante.backend.service;

import com.umarestaurante.backend.models.logistica;
import com.umarestaurante.backend.repository.LogisticaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LogisticaService {

    private final LogisticaRepository logisticaRepository;

    public LogisticaService(LogisticaRepository logisticaRepository) {
        this.logisticaRepository = logisticaRepository;
    }

    public List<logistica> listarTodos() {
        return logisticaRepository.findAll();
    }

    public Optional<logistica> buscarPorId(Long id) {
        return logisticaRepository.findById(id);
    }

    public logistica crearEntrega(logistica entrega) {
        if (entrega.getEstado() == null || entrega.getEstado().isBlank()) {
            entrega.setEstado("PENDIENTE");
        }
        if (entrega.getFechaAsignacion() == null) {
            entrega.setFechaAsignacion(LocalDateTime.now());
        }
        return logisticaRepository.save(entrega);
    }

    public Optional<logistica> actualizarEstado(Long id, String nuevoEstado) {
        return logisticaRepository.findById(id).map(entrega -> {
            entrega.setEstado(nuevoEstado);
            if ("ENTREGADA".equalsIgnoreCase(nuevoEstado)) {
                entrega.setFechaEntrega(LocalDateTime.now());
            }
            return logisticaRepository.save(entrega);
        });
    }

    public void eliminar(Long id) {
        logisticaRepository.deleteById(id);
    }
}