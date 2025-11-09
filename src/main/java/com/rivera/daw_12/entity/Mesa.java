package com.rivera.daw_12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mesas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMesa;

    @NotNull(message = "El número de mesa es obligatorio")
    @Min(value = 1, message = "El número de mesa debe ser mayor a 0")
    @Column(unique = true, nullable = false)
    private Integer numero;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser al menos 1")
    @Max(value = 20, message = "La capacidad máxima es 20 personas")
    @Column(nullable = false)
    private Integer capacidad;

    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false, length = 20)
    private String estado; // DISPONIBLE, OCUPADA, RESERVADA, MANTENIMIENTO

    // Constantes para los estados
    public static final String DISPONIBLE = "DISPONIBLE";
    public static final String OCUPADA = "OCUPADA";
    public static final String RESERVADA = "RESERVADA";
    public static final String MANTENIMIENTO = "MANTENIMIENTO";
}