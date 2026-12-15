package com.umarestaurante.backend.service;

import com.umarestaurante.backend.model.Cliente;
import com.umarestaurante.backend.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> traerTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> traerUno(Long id) {
        return clienteRepository.findById(id);
    }

    @Transactional
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Transactional
    public Optional<Cliente> editar(Long id, Cliente clienteActualizado) {
        return clienteRepository.findById(id)
                .map(clienteExiste -> {
                    clienteExiste.setNombre(clienteActualizado.getNombre());
                    clienteExiste.setTelefono(clienteActualizado.getTelefono());
                    clienteExiste.setEmail(clienteActualizado.getEmail());
                    return clienteRepository.save(clienteExiste);
                });
    }

    @Transactional
    public boolean eliminar(Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Búsqueda rápida por teléfono en caja o portal OTP
    public Optional<Cliente> buscarPorTelefono(String telefono) {
        return clienteRepository.findByTelefono(telefono);
    }
}