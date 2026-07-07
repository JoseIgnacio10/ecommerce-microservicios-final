package com.example.Soporte.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Modelo de transferencia de datos (DTO) para registrar o actualizar un ticket de soporte")
public class SoporteDto {

    @Schema(
            description = "ID del usuario",
            example = "5",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El ID de usuario es obligatorio")
    private Long usuarioId;

    @Schema(
            description = "Asunto del ticket",
            example = "No puedo iniciar sesión",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El asunto no puede estar vacío")
    private String asunto;

    @Schema(
            description = "Descripción del problema",
            example = "Al intentar ingresar al sistema aparece un error de autenticación.",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "La descripción del problema es obligatoria")
    private String descripcion;

    @Schema(
            description = "Estado del ticket",
            example = "ABIERTO",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El estado del ticket es obligatorio")
    private String estado;

}