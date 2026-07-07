package com.example.Ordenes.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ordenes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa una orden de compra registrada en el sistema")
public class OrdenesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Identificador único de la orden",
            example = "1"
    )
    private Long id;

    @NotNull(message = "El ID del usuario es obligatorio")
    @Column(name = "usuario_id", nullable = false)
    @Schema(
            description = "Identificador del usuario que realiza la compra",
            example = "15"
    )
    private Long usuarioId;

    @NotNull(message = "El total de la orden es obligatorio")
    @Column(nullable = false)
    @Schema(
            description = "Monto total de la orden",
            example = "35000"
    )
    private Integer total;

    @NotBlank(message = "El estado de la orden es obligatorio")
    @Column(nullable = false, length = 30)
    @Schema(
            description = "Estado actual de la orden",
            example = "PENDIENTE"
    )
    private String estado;

}