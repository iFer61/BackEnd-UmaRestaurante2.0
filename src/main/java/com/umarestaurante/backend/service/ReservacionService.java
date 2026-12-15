package com.umarestaurante.backend.service;

import com.umarestaurante.backend.model.Reservacion;
import com.umarestaurante.backend.repository.ClienteRepository;
import com.umarestaurante.backend.repository.ReservacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ReservacionService {

    private final ReservacionRepository reservacionRepository;
    private final ClienteRepository clienteRepository;

    public ReservacionService(ReservacionRepository reservacionRepository, ClienteRepository clienteRepository) {
        this.reservacionRepository = reservacionRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Reservacion> traerTodos() {
        return reservacionRepository.findAll();
    }

    public Optional<Reservacion> traerUno(Long id) {
        return reservacionRepository.findById(id);
    }

    @Transactional
    public Reservacion guardar(Reservacion reservacion) {
        if (reservacion.getCliente() != null && reservacion.getCliente().getIdCliente() != null) {
            clienteRepository.findById(reservacion.getCliente().getIdCliente())
                    .ifPresent(reservacion::setCliente);
        }
        return reservacionRepository.save(reservacion);
    }

    @Transactional
    public Optional<Reservacion> editar(Long id, Reservacion reservaActualizada) {
        return reservacionRepository.findById(id)
                .map(reservaExiste -> {
                    reservaExiste.setFechaHora(reservaActualizada.getFechaHora());
                    reservaExiste.setNumeroPersonas(reservaActualizada.getNumeroPersonas());
                    reservaExiste.setEstado(reservaActualizada.getEstado());
                    if (reservaActualizada.getMesa() != null) {
                        reservaExiste.setMesa(reservaActualizada.getMesa());
                    }
                    return reservacionRepository.save(reservaExiste);
                });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (reservacionRepository.existsById(id)) {
            reservacionRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Especial: Listar reservaciones de un cliente específico
    public List<Reservacion> traerPorCliente(Long idCliente) {
        return reservacionRepository.findByCliente_IdCliente(idCliente);
    }
}