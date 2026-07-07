package com.example.Soporte.Controller;

import com.example.Soporte.Dto.SoporteDto;
import com.example.Soporte.Model.SoporteModel;
import com.example.Soporte.Service.SoporteService;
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
@RequestMapping("/api/soporte")
@Tag(name = "Módulo Soporte", description = "Gestión de tickets de soporte de usuarios")
public class SoporteController {

    @Autowired
    private SoporteService soporteService;

    @GetMapping
    @Operation(summary = "Listar tickets de soporte")
    @ApiResponse(responseCode = "200", description = "Tickets obtenidos correctamente")
    public ResponseEntity<List<SoporteModel>> listar() {
        log.info("[API REST] Listando tickets de soporte");
        return ResponseEntity.ok(soporteService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar ticket por ID")
    @ApiResponse(responseCode = "200", description = "Ticket encontrado")
    @ApiResponse(responseCode = "404", description = "Ticket no encontrado")
    public ResponseEntity<SoporteModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando ticket con ID: {}", id);

        return soporteService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear ticket de soporte")
    @ApiResponse(responseCode = "201", description = "Ticket creado correctamente")
    public ResponseEntity<SoporteModel> guardar(@Valid @RequestBody SoporteDto dto) {
        log.info("[API REST] Creando ticket de soporte");

        SoporteModel ticket = soporteService.crearTicket(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ticket de soporte")
    @ApiResponse(responseCode = "200", description = "Ticket actualizado correctamente")
    @ApiResponse(responseCode = "404", description = "Ticket no encontrado")
    public ResponseEntity<SoporteModel> actualizar(@PathVariable Long id,
                                                   @Valid @RequestBody SoporteDto dto) {

        log.info("[API REST] Actualizando ticket con ID: {}", id);

        return soporteService.actualizarTicket(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar ticket de soporte")
    @ApiResponse(responseCode = "204", description = "Ticket eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Ticket no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando ticket con ID: {}", id);

        boolean eliminado = soporteService.eliminarTicket(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}