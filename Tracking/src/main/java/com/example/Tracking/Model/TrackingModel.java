package com.example.Tracking.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tracking")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa el seguimiento de un envío")
public class TrackingModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del seguimiento", example = "1")
    private Long id;

    @NotNull(message = "El ID del envío es obligatorio")
    @Column(name = "envio_id", nullable = false)
    @Schema(description = "ID del envío asociado", example = "15")
    private Long envioId;

    @NotBlank(message = "La ubicación no puede estar vacía")
    @Column(nullable = false)
    @Schema(description = "Ubicación actual del envío", example = "Centro de Distribución Santiago")
    private String ubicacion;

    @NotBlank(message = "El estado no puede estar vacío")
    @Column(nullable = false)
    @Schema(description = "Estado actual del envío", example = "EN_TRANSITO")
    private String estado;

}