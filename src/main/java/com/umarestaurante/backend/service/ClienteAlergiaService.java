package com.umarestaurante.backend.service;

import com.umarestaurante.backend.model.ClienteAlergia;
import com.umarestaurante.backend.repository.AlergiaRepository;
import com.umarestaurante.backend.repository.ClienteAlergiaRepository;
import com.umarestaurante.backend.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteAlergiaService {

    private final ClienteAlergiaRepository clienteAlergiaRepository;
    private final ClienteRepository clienteRepository;
    private final AlergiaRepository alergiaRepository;

    public ClienteAlergiaService(ClienteAlergiaRepository clienteAlergiaRepository,
                                 ClienteRepository clienteRepository,
                                 AlergiaRepository alergiaRepository) {
        this.clienteAlergiaRepository = clienteAlergiaRepository;
        this.clienteRepository = clienteRepository;
        this.alergiaRepository = alergiaRepository;
    }

    public List<ClienteAlergia> traerTodos() {
        return clienteAlergiaRepository.findAll();
    }

    public Optional<ClienteAlergia> traerUno(Long id) {
        return clienteAlergiaRepository.findById(id);
    }

    @Transactional
    public ClienteAlergia guardar(ClienteAlergia clienteAlergia) {
        if (clienteAlergia.getCliente() != null && clienteAlergia.getCliente().getIdCliente() != null) {
            clienteRepository.findById(clienteAlergia.getCliente().getIdCliente())
                    .ifPresent(clienteAlergia::setCliente);
        }
        if (clienteAlergia.getAlergia() != null && clienteAlergia.getAlergia().getIdAlergia() != null) {
            alergiaRepository.findById(clienteAlergia.getAlergia().getIdAlergia())
                    .ifPresent(clienteAlergia::setAlergia);
        }
        return clienteAlergiaRepository.save(clienteAlergia);
    }

    @Transactional
    public Optional<ClienteAlergia> editar(Long id, ClienteAlergia actualizada) {
        return clienteAlergiaRepository.findById(id)
                .map(existe -> {
                    existe.setNivelSeveridad(actualizada.getNivelSeveridad());
                    existe.setObservaciones(actualizada.getObservaciones());
                    return clienteAlergiaRepository.save(existe);
                });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (clienteAlergiaRepository.existsById(id)) {
            clienteAlergiaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Especial: Obtener perfil de alergias de un cliente para filtrado del menú
    public List<ClienteAlergia> traerPorCliente(Long idCliente) {
        return clienteAlergiaRepository.findByCliente_IdCliente(idCliente);
    }
}