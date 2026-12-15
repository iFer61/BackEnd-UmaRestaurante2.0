package com.umarestaurante.backend.service;

import com.umarestaurante.backend.models.alergenos;
import com.umarestaurante.backend.repository.AlergenosRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AlergenosService {

    private final AlergenosRepository alergenosRepository;

    public AlergenosService(AlergenosRepository alergenosRepository) {
        this.alergenosRepository = alergenosRepository;
    }

    public List<alergenos> listarTodos() {
        return alergenosRepository.findAll();
    }

    public List<alergenos> buscarPorProducto(Long productoId) {
        return alergenosRepository.findByProductoId(productoId);
    }

    public Optional<alergenos> buscarPorId(Long id) {
        return alergenosRepository.findById(id);
    }

    public alergenos guardar(alergenos item) {
        return alergenosRepository.save(item);
    }

    public void eliminar(Long id) {
        alergenosRepository.deleteById(id);
    }
}