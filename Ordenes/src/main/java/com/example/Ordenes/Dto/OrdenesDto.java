package com.example.Ordenes.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "DTO utilizado para crear y actualizar órdenes de compra")
public class OrdenesDto {

    @NotNull(message = "El ID del usuario es obligatorio")
    @Schema(
            description = "Identificador del usuario que realiza la compra",
            example = "15",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long usuarioId;

    @NotNull(message = "El total de la orden es obligatorio")
    @Min(value = 0, message = "El total no puede ser negativo")
    @Schema(
            description = "Monto total de la orden",
            example = "35000",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer total;

    @NotBlank(message = "El estado de la orden es obligatorio")
    @Schema(
            description = "Estado actual de la orden",
            example = "PENDIENTE",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String estado;
}