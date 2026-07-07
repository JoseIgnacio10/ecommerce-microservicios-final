package com.example.Tracking.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Modelo de transferencia de datos (DTO) para registrar o actualizar un seguimiento")
public class TrackingDto {

    @Schema(
            description = "ID del envío",
            example = "15",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El ID del envío es obligatorio")
    private Long envioId;

    @Schema(
            description = "Ubicación actual del envío",
            example = "Centro de Distribución Santiago",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "La ubicación no puede estar vacía")
    private String ubicacion;

    @Schema(
            description = "Estado actual del envío",
            example = "EN_TRANSITO",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El estado no puede estar vacío")
    private String estado;

}