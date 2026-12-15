package com.umarestaurante.backend.service;

import com.umarestaurante.backend.model.Alergia;
import com.umarestaurante.backend.repository.AlergiaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class AlergiaService {

    private final AlergiaRepository alergiaRepository;

    public AlergiaService(AlergiaRepository alergiaRepository) {
        this.alergiaRepository = alergiaRepository;
    }

    public List<Alergia> traerTodos() {
        return alergiaRepository.findAll();
    }

    public Optional<Alergia> traerUno(Long id) {
        return alergiaRepository.findById(id);
    }

    @Transactional
    public Alergia guardar(Alergia alergia) {
        return alergiaRepository.save(alergia);
    }

    @Transactional
    public Optional<Alergia> editar(Long id, Alergia alergiaActualizada) {
        return alergiaRepository.findById(id)
                .map(alergiaExiste -> {
                    alergiaExiste.setNombre(alergiaActualizada.getNombre());
                    alergiaExiste.setDescripcion(alergiaActualizada.getDescripcion());
                    return alergiaRepository.save(alergiaExiste);
                });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (alergiaRepository.existsById(id)) {
            alergiaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}