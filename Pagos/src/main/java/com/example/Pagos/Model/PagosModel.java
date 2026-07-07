package com.example.Pagos.Model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pagos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa un pago asociado a una orden")
public class PagosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del pago", example = "1")
    private Long id;

    @NotNull(message = "El ID de la orden es obligatorio")
    @Column(name = "orden_id", nullable = false)
    @Schema(description = "Identificador de la orden asociada al pago", example = "10")
    private Long ordenId;

    @NotBlank(message = "El método de pago es obligatorio")
    @Column(name = "metodo_pago", nullable = false, length = 50)
    @Schema(description = "Método utilizado para realizar el pago", example = "TARJETA")
    private String metodoPago;

    @NotBlank(message = "El estado del pago es obligatorio")
    @Column(nullable = false, length = 30)
    @Schema(description = "Estado actual del pago", example = "APROBADO")
    private String estado;

}