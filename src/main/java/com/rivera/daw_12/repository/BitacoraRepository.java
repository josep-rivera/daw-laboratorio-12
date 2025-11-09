package com.rivera.daw_12.repository;

import com.rivera.daw_12.entity.Bitacora;
import com.rivera.daw_12.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BitacoraRepository extends JpaRepository<Bitacora, Long> {
    List<Bitacora> findByUsuario(Usuario usuario);
    List<Bitacora> findByTabla(String tabla);
    List<Bitacora> findByFechaHoraBetween(LocalDateTime inicio, LocalDateTime fin);
}