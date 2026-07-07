package com.example.Notificaciones.Controller;

import com.example.Notificaciones.Dto.NotificacionesDto;
import com.example.Notificaciones.Model.NotificacionesModel;
import com.example.Notificaciones.Service.NotificacionesService;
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
@RequestMapping("/api/notificaciones")
@Tag(name = "Módulo Notificaciones", description = "Gestión de notificaciones del sistema")
public class NotificacionController {

    @Autowired
    private NotificacionesService notificacionesService;

    @GetMapping
    @Operation(summary = "Listar notificaciones")
    @ApiResponse(responseCode = "200", description = "Notificaciones obtenidas correctamente")
    public ResponseEntity<List<NotificacionesModel>> listar() {
        log.info("[API REST] Listando notificaciones");
        return ResponseEntity.ok(notificacionesService.obtenerTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar notificación por ID")
    @ApiResponse(responseCode = "200", description = "Notificación encontrada")
    @ApiResponse(responseCode = "404", description = "Notificación no encontrada")
    public ResponseEntity<NotificacionesModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando notificación con ID: {}", id);

        return notificacionesService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar notificaciones por usuario")
    @ApiResponse(responseCode = "200", description = "Notificaciones del usuario obtenidas correctamente")
    public ResponseEntity<List<NotificacionesModel>> buscarPorUsuario(@PathVariable Long usuarioId) {
        log.info("[API REST] Buscando notificaciones del usuario ID: {}", usuarioId);
        return ResponseEntity.ok(notificacionesService.obtenerPorUsuario(usuarioId));
    }

    @PostMapping
    @Operation(summary = "Crear notificación")
    @ApiResponse(responseCode = "201", description = "Notificación creada correctamente")
    public ResponseEntity<NotificacionesModel> enviar(@Valid @RequestBody NotificacionesDto dto) {
        log.info("[API REST] Creando notificación");

        NotificacionesModel notificacion = notificacionesService.registrarNotificacion(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(notificacion);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar notificación")
    @ApiResponse(responseCode = "200", description = "Notificación actualizada correctamente")
    @ApiResponse(responseCode = "404", description = "Notificación no encontrada")
    public ResponseEntity<NotificacionesModel> actualizar(@PathVariable Long id,
                                                          @Valid @RequestBody NotificacionesDto dto) {

        log.info("[API REST] Actualizando notificación con ID: {}", id);

        return notificacionesService.actualizarNotificacion(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar notificación")
    @ApiResponse(responseCode = "204", description = "Notificación eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Notificación no encontrada")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando notificación con ID: {}", id);

        boolean eliminado = notificacionesService.eliminarNotificacion(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}