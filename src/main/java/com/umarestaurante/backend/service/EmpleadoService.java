package com.umarestaurante.backend.service;

import com.umarestaurante.backend.models.empleado;
import com.umarestaurante.backend.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public List<empleado> listarTodos() {
        return empleadoRepository.findAll();
    }

    public Optional<empleado> buscarPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    public empleado guardar(empleado emp) {
        return empleadoRepository.save(emp);
    }

    public Optional<empleado> validarPin(String pin) {
        return empleadoRepository.findByPinAndActivoTrue(pin);
    }

    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }
}