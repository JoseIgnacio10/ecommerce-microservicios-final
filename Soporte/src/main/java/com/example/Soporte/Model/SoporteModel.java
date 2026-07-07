package com.example.Soporte.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "soporte")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa un ticket de soporte generado por un usuario")
public class SoporteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del ticket", example = "1")
    private Long id;

    @NotNull(message = "El ID del usuario es obligatorio")
    @Column(name = "usuario_id", nullable = false)
    @Schema(description = "ID del usuario que genera el ticket", example = "5")
    private Long usuarioId;

    @NotBlank(message = "El asunto no puede estar vacío")
    @Column(nullable = false, length = 100)
    @Schema(description = "Asunto del ticket", example = "No puedo iniciar sesión")
    private String asunto;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(nullable = false, length = 1000)
    @Schema(description = "Descripción detallada del problema", example = "Al intentar ingresar al sistema aparece un error de autenticación.")
    private String descripcion;

    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false, length = 30)
    @Schema(description = "Estado actual del ticket", example = "ABIERTO")
    private String estado;

}