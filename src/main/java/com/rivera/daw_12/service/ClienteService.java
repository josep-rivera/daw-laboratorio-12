package com.rivera.daw_12.service;

import com.rivera.daw_12.entity.Cliente;
import com.rivera.daw_12.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    // Listar todos los clientes
    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    // Listar clientes activos
    @Transactional(readOnly = true)
    public List<Cliente> listarActivos() {
        return clienteRepository.findByEstado(true);
    }

    // Obtener cliente por ID
    @Transactional(readOnly = true)
    public Cliente obtenerPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    // Obtener cliente por DNI
    @Transactional(readOnly = true)
    public Cliente obtenerPorDni(String dni) {
        return clienteRepository.findByDni(dni)
                .orElse(null);
    }

    // Guardar nuevo cliente
    @Transactional
    public Cliente guardar(Cliente cliente) {
        // Validar DNI único
        if (clienteRepository.existsByDni(cliente.getDni())) {
            throw new RuntimeException("Ya existe un cliente con el DNI: " + cliente.getDni());
        }
        cliente.setEstado(true);
        return clienteRepository.save(cliente);
    }

    // Actualizar cliente
    @Transactional
    public Cliente actualizar(Long id, Cliente clienteActualizado) {
        Cliente clienteExistente = obtenerPorId(id);

        // Validar DNI único si cambió
        if (!clienteExistente.getDni().equals(clienteActualizado.getDni()) &&
                clienteRepository.existsByDni(clienteActualizado.getDni())) {
            throw new RuntimeException("Ya existe un cliente con el DNI: " + clienteActualizado.getDni());
        }

        clienteExistente.setDni(clienteActualizado.getDni());
        clienteExistente.setNombres(clienteActualizado.getNombres());
        clienteExistente.setApellidos(clienteActualizado.getApellidos());
        clienteExistente.setTelefono(clienteActualizado.getTelefono());
        clienteExistente.setCorreo(clienteActualizado.getCorreo());

        return clienteRepository.save(clienteExistente);
    }

    // Eliminar (lógico) cliente
    @Transactional
    public void eliminar(Long id) {
        Cliente cliente = obtenerPorId(id);
        cliente.setEstado(false);
        clienteRepository.save(cliente);
    }

    // Activar cliente
    @Transactional
    public void activar(Long id) {
        Cliente cliente = obtenerPorId(id);
        cliente.setEstado(true);
        clienteRepository.save(cliente);
    }
}