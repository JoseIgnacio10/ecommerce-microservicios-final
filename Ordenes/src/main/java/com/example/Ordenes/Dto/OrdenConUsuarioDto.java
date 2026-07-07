package com.example.Ordenes.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO que representa una orden junto con la información del usuario asociado")
public class OrdenConUsuarioDto {

    @Schema(description = "Identificador único de la orden", example = "1")
    private Long id;

    @Schema(description = "Identificador del usuario que realizó la orden", example = "15")
    private Long usuarioId;

    @Schema(description = "Monto total de la orden", example = "35000")
    private Integer total;

    @Schema(description = "Estado actual de la orden", example = "PENDIENTE")
    private String estado;

    @Schema(description = "Información del usuario obtenida desde el microservicio Usuario")
    private UsuarioJsonDto usuario;

}