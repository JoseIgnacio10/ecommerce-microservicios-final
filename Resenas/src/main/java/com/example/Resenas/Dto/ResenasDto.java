package com.example.Resenas.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Modelo de transferencia de datos (DTO) para registrar o actualizar una reseña")
public class ResenasDto {

    @Schema(
            description = "ID del producto",
            example = "5",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El ID del producto es obligatorio")
    private Long productoId;

    @Schema(
            description = "ID del usuario",
            example = "2",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "El ID del usuario es obligatorio")
    private Long usuarioId;

    @Schema(
            description = "Calificación del producto",
            example = "5",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "La calificación es obligatoria")
    @Min(value = 1, message = "La calificación mínima es 1")
    @Max(value = 5, message = "La calificación máxima es 5")
    private Integer calificacion;

    @Schema(
            description = "Comentario de la reseña",
            example = "Excelente producto, muy recomendable.",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "El comentario no puede estar vacío")
    private String comentario;

}