package com.example.Tracking.Controller;

import com.example.Tracking.Dto.TrackingDto;
import com.example.Tracking.Model.TrackingModel;
import com.example.Tracking.Service.TrackingService;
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
@RequestMapping("/api/tracking")
@Tag(name = "Módulo Tracking", description = "Gestión del seguimiento de envíos")
public class TrackingController {

    @Autowired
    private TrackingService trackingService;

    @GetMapping
    @Operation(summary = "Listar puntos de tracking")
    @ApiResponse(responseCode = "200", description = "Puntos de tracking obtenidos correctamente")
    public ResponseEntity<List<TrackingModel>> listar() {
        log.info("[API REST] Listando puntos de tracking");
        return ResponseEntity.ok(trackingService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar tracking por ID")
    @ApiResponse(responseCode = "200", description = "Tracking encontrado")
    @ApiResponse(responseCode = "404", description = "Tracking no encontrado")
    public ResponseEntity<TrackingModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando tracking con ID: {}", id);

        return trackingService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear punto de tracking")
    @ApiResponse(responseCode = "201", description = "Punto de tracking creado correctamente")
    public ResponseEntity<TrackingModel> guardar(@Valid @RequestBody TrackingDto dto) {
        log.info("[API REST] Creando punto de tracking");

        TrackingModel tracking = trackingService.crearPunto(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(tracking);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tracking")
    @ApiResponse(responseCode = "200", description = "Tracking actualizado correctamente")
    @ApiResponse(responseCode = "404", description = "Tracking no encontrado")
    public ResponseEntity<TrackingModel> actualizar(@PathVariable Long id,
                                                    @Valid @RequestBody TrackingDto dto) {

        log.info("[API REST] Actualizando tracking con ID: {}", id);

        return trackingService.actualizarPunto(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tracking")
    @ApiResponse(responseCode = "204", description = "Tracking eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Tracking no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando tracking con ID: {}", id);

        boolean eliminado = trackingService.eliminarPunto(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}