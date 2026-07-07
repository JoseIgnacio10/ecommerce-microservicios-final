package com.example.Ordenes.Dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO utilizado para representar la respuesta remota del microservicio Usuario")
public class UsuarioJsonDto {

    @Schema(description = "Identificador del usuario", example = "15")
    private Long id;

    @Schema(description = "Nombre del usuario", example = "Juan Pérez")
    private String nombre;

    @Schema(description = "Correo del usuario", example = "juan@email.com")
    private String correo;
}