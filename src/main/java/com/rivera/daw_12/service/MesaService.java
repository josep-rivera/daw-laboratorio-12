package com.rivera.daw_12.service;

import com.rivera.daw_12.entity.Mesa;
import com.rivera.daw_12.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MesaService {

    private final MesaRepository mesaRepository;

    // Listar todas las mesas
    @Transactional(readOnly = true)
    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }

    // Listar mesas por estado
    @Transactional(readOnly = true)
    public List<Mesa> listarPorEstado(String estado) {
        return mesaRepository.findByEstado(estado);
    }

    // Listar mesas disponibles
    @Transactional(readOnly = true)
    public List<Mesa> listarDisponibles() {
        return mesaRepository.findByEstado(Mesa.DISPONIBLE);
    }

    // Obtener mesa por ID
    @Transactional(readOnly = true)
    public Mesa obtenerPorId(Long id) {
        return mesaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa no encontrada con ID: " + id));
    }

    // Guardar nueva mesa
    @Transactional
    public Mesa guardar(Mesa mesa) {
        // Validar número único
        if (mesaRepository.existsByNumero(mesa.getNumero())) {
            throw new RuntimeException("Ya existe una mesa con el número: " + mesa.getNumero());
        }
        mesa.setEstado(Mesa.DISPONIBLE);
        return mesaRepository.save(mesa);
    }

    // Actualizar mesa
    @Transactional
    public Mesa actualizar(Long id, Mesa mesaActualizada) {
        Mesa mesaExistente = obtenerPorId(id);

        // Validar número único si cambió
        if (!mesaExistente.getNumero().equals(mesaActualizada.getNumero()) &&
                mesaRepository.existsByNumero(mesaActualizada.getNumero())) {
            throw new RuntimeException("Ya existe una mesa con el número: " + mesaActualizada.getNumero());
        }

        mesaExistente.setNumero(mesaActualizada.getNumero());
        mesaExistente.setCapacidad(mesaActualizada.getCapacidad());

        return mesaRepository.save(mesaExistente);
    }

    // Cambiar estado de mesa
    @Transactional
    public Mesa cambiarEstado(Long id, String nuevoEstado) {
        Mesa mesa = obtenerPorId(id);

        // Validar estado
        if (!esEstadoValido(nuevoEstado)) {
            throw new RuntimeException("Estado inválido: " + nuevoEstado);
        }

        mesa.setEstado(nuevoEstado);
        return mesaRepository.save(mesa);
    }

    // Ocupar mesa
    @Transactional
    public Mesa ocuparMesa(Long id) {
        return cambiarEstado(id, Mesa.OCUPADA);
    }

    // Liberar mesa
    @Transactional
    public Mesa liberarMesa(Long id) {
        return cambiarEstado(id, Mesa.DISPONIBLE);
    }

    // Eliminar mesa
    @Transactional
    public void eliminar(Long id) {
        Mesa mesa = obtenerPorId(id);

        // Solo se puede eliminar si está disponible
        if (!Mesa.DISPONIBLE.equals(mesa.getEstado())) {
            throw new RuntimeException("No se puede eliminar una mesa que no está disponible");
        }

        mesaRepository.deleteById(id);
    }

    // Validar estado
    private boolean esEstadoValido(String estado) {
        return Mesa.DISPONIBLE.equals(estado) ||
                Mesa.OCUPADA.equals(estado) ||
                Mesa.RESERVADA.equals(estado) ||
                Mesa.MANTENIMIENTO.equals(estado);
    }
}