package com.example.Notificaciones.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Objeto de transferencia de datos para la creación y actualización de notificaciones")
public class NotificacionesDto {

    @NotNull(message = "El ID del usuario es obligatorio")
    @Schema(
            description = "Identificador del usuario que recibirá la notificación",
            example = "99",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private Long usuarioId;

    @NotBlank(message = "El tipo de notificación es obligatorio")
    @Schema(
            description = "Canal por el cual se enviará la notificación",
            example = "EMAIL",
            allowableValues = {"EMAIL", "SMS", "PUSH"},
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String tipo;

    @NotBlank(message = "El mensaje es obligatorio")
    @Schema(
            description = "Contenido de la notificación",
            example = "Su pedido #4521 ha sido despachado con éxito.",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    private String mensaje;

}