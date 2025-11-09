package com.rivera.daw_12.service;

import com.rivera.daw_12.entity.Bitacora;
import com.rivera.daw_12.entity.Usuario;
import com.rivera.daw_12.repository.BitacoraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BitacoraService {

    private final BitacoraRepository bitacoraRepository;

    // Registrar acción en bitácora
    @Transactional
    public Bitacora registrarAccion(Usuario usuario, String accion, String tabla, String operacion) {
        Bitacora bitacora = new Bitacora();
        bitacora.setUsuario(usuario);
        bitacora.setAccion(accion);
        bitacora.setTabla(tabla);
        bitacora.setOperacion(operacion);
        bitacora.setFechaHora(LocalDateTime.now());

        return bitacoraRepository.save(bitacora);
    }

    // Listar todas las entradas
    @Transactional(readOnly = true)
    public List<Bitacora> listarTodas() {
        return bitacoraRepository.findAll();
    }

    // Listar por usuario
    @Transactional(readOnly = true)
    public List<Bitacora> listarPorUsuario(Usuario usuario) {
        return bitacoraRepository.findByUsuario(usuario);
    }

    // Listar por tabla
    @Transactional(readOnly = true)
    public List<Bitacora> listarPorTabla(String tabla) {
        return bitacoraRepository.findByTabla(tabla);
    }

    // Listar por rango de fechas
    @Transactional(readOnly = true)
    public List<Bitacora> listarPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return bitacoraRepository.findByFechaHoraBetween(inicio, fin);
    }
}