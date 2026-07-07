package com.example.Notificaciones.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "notificaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa una notificación enviada a un usuario")
public class NotificacionesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Identificador único de la notificación",
            example = "1"
    )
    private Long id;

    @NotNull(message = "El ID del usuario es obligatorio")
    @Column(name = "usuario_id", nullable = false)
    @Schema(
            description = "Identificador del usuario que recibe la notificación",
            example = "99"
    )
    private Long usuarioId;

    @NotBlank(message = "El tipo de notificación es obligatorio")
    @Column(nullable = false, length = 50)
    @Schema(
            description = "Canal de envío de la notificación",
            example = "EMAIL"
    )
    private String tipo;

    @NotBlank(message = "El mensaje es obligatorio")
    @Column(nullable = false, length = 255)
    @Schema(
            description = "Contenido del mensaje enviado al usuario",
            example = "Su pedido #4521 ha sido despachado con éxito."
    )
    private String mensaje;

}