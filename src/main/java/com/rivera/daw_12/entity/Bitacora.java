package com.rivera.daw_12.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bitacora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBitacora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String accion; // Descripción de la acción realizada

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @Column(length = 50)
    private String tabla; // Tabla afectada (clientes, mesas, etc.)

    @Column(length = 20)
    private String operacion; // CREATE, UPDATE, DELETE

    @PrePersist
    protected void onCreate() {
        fechaHora = LocalDateTime.now();
    }
}