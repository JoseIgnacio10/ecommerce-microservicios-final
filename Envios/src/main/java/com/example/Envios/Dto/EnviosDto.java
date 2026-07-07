package com.example.Envios.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Objeto de transferencia de datos para la creación o actualización de envíos")
public class EnviosDto {

    @NotNull(message = "El ID de la orden es obligatorio")
    @Schema(
            description = "Identificador único de la orden asociada",
            example = "105",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long ordenId;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 255, message = "La dirección no puede superar los 255 caracteres")
    @Schema(
            description = "Dirección donde será entregado el pedido",
            example = "Av. Concha y Toro 3400, Puente Alto",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String direccion;

    @NotBlank(message = "El estado del envío es obligatorio")
    @Size(max = 30, message = "El estado no puede superar los 30 caracteres")
    @Schema(
            description = "Estado actual del envío",
            example = "PENDIENTE",
            allowableValues = {
                    "PENDIENTE",
                    "EN_CAMINO",
                    "ENTREGADO"
            },
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String estado;
}