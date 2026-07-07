package com.example.Inventario.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Objeto de transferencia de datos para la creación y actualización del inventario")
public class InventarioDto {

    @NotNull(message = "El ID del producto es obligatorio")
    @Schema(
            description = "Identificador del producto asociado",
            example = "1512",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long productoId;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0, message = "La cantidad no puede ser negativa")
    @Schema(
            description = "Cantidad disponible en inventario",
            example = "45",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Integer cantidad;

}