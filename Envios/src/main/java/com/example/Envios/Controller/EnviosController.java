package com.example.Envios.Controller;

import com.example.Envios.Dto.EnviosDto;
import com.example.Envios.Model.Envios;
import com.example.Envios.Service.EnviosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/envios")
@Tag(name = "Módulo de Envíos", description = "Gestión de envíos y seguimiento de despachos")
public class EnviosController {

    @Autowired
    private EnviosService enviosService;

    @GetMapping
    @Operation(summary = "Listar envíos")
    @ApiResponse(responseCode = "200", description = "Lista obtenida correctamente")
    public ResponseEntity<List<Envios>> listar() {
        log.info("[API REST] Listando envíos");
        return ResponseEntity.ok(enviosService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar envío por ID")
    @ApiResponse(responseCode = "200", description = "Envío encontrado")
    @ApiResponse(responseCode = "404", description = "Envío no encontrado")
    public ResponseEntity<Envios> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando envío con ID: {}", id);

        return enviosService.obtenerPorId(id)
                .map(envio -> ResponseEntity.ok(envio))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    @Operation(summary = "Crear envío")
    @ApiResponse(responseCode = "201", description = "Envío creado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<Envios> guardar(@Valid @RequestBody EnviosDto dto) {
        log.info("[API REST] Creando envío");

        Envios nuevoEnvio = enviosService.crearEnvio(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEnvio);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar envío")
    @ApiResponse(responseCode = "200", description = "Envío actualizado correctamente")
    @ApiResponse(responseCode = "404", description = "Envío no encontrado")
    public ResponseEntity<Envios> actualizar(@PathVariable Long id,
                                             @Valid @RequestBody EnviosDto dto) {
        log.info("[API REST] Actualizando envío con ID: {}", id);

        return enviosService.actualizarEnvio(id, dto)
                .map(envio -> ResponseEntity.ok(envio))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar envío")
    @ApiResponse(responseCode = "204", description = "Envío eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Envío no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("[API REST] Eliminando envío con ID: {}", id);

        boolean eliminado = enviosService.eliminarEnvio(id);

        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();
    }
}