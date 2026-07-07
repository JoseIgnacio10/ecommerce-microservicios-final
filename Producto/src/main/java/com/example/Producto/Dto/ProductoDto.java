package com.example.Producto.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Modelo de transferencia de datos (DTO) para registrar o actualizar un producto")
public class ProductoDto {

    @Schema(
            description = "Nombre del producto",
            example = "Notebook Lenovo IdeaPad",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El nombre del producto no puede estar vacío")
    private String nombre;

    @Schema(
            description = "Precio del producto",
            example = "599990",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El precio no puede ser nulo")
    @Min(value = 1, message = "El precio debe ser mayor a 0")
    private Integer precio;

}