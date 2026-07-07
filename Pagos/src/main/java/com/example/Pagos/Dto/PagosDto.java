package com.example.Pagos.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Modelo de transferencia de datos (DTO) para registrar o actualizar un pago")
public class PagosDto {

    @Schema(
            description = "Identificador único de la orden asociada al pago",
            example = "10",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El ID de la orden es obligatorio")
    private Long ordenId;

    @Schema(
            description = "Método utilizado para realizar el pago",
            example = "TARJETA",
            allowableValues = {"TARJETA", "TRANSFERENCIA", "EFECTIVO"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El método de pago no puede estar vacío")
    private String metodoPago;

    @Schema(
            description = "Estado actual del pago",
            example = "APROBADO",
            allowableValues = {"PENDIENTE", "APROBADO", "RECHAZADO"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El estado del pago no puede estar vacío")
    private String estado;
}